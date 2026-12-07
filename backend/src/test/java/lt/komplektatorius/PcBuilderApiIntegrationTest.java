package lt.komplektatorius;

import static org.assertj.core.api.Assertions.assertThat;

import java.net.CookieManager;
import java.net.CookiePolicy;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@Testcontainers
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class PcBuilderApiIntegrationTest {
    @org.springframework.beans.factory.annotation.Autowired
    org.springframework.jdbc.core.JdbcTemplate jdbc;

    @org.springframework.beans.factory.annotation.Autowired
    org.flywaydb.core.Flyway flyway;

    private final tools.jackson.databind.json.JsonMapper json = new tools.jackson.databind.json.JsonMapper();
    private static final String MEMBER_EMAIL = "narys@example.lt";
    private static final String MEMBER_PASSWORD = "Password1";
    private static final Pattern ACCESS_TOKEN = Pattern.compile("\\\"accessToken\\\":\\\"([^\\\"]+)\\\"");

    @Container
    static final PostgreSQLContainer<?> POSTGRES = new PostgreSQLContainer<>("postgres:17-alpine")
            .withDatabaseName("pc_builder_test")
            .withUsername("test")
            .withPassword("test");

    @DynamicPropertySource
    static void properties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", POSTGRES::getJdbcUrl);
        registry.add("spring.datasource.username", POSTGRES::getUsername);
        registry.add("spring.datasource.password", POSTGRES::getPassword);
        registry.add("app.jwt.secret", () -> Base64.getEncoder().encodeToString(
                "integration-test-secret-key-at-least-32-bytes".getBytes(StandardCharsets.UTF_8)));
        registry.add("app.allowed-origin", () -> "http://localhost:5173");
        registry.add("app.cookie.secure", () -> false);
    }

    @LocalServerPort
    int port;

    HttpClient client;

    @BeforeEach
    void clientWithCookies() {
        CookieManager cookies = new CookieManager(null, CookiePolicy.ACCEPT_ALL);
        client = HttpClient.newBuilder().cookieHandler(cookies).connectTimeout(Duration.ofSeconds(5)).build();
    }

    @Test
    void bundledReactPagesAndAssetsAreServedWithoutOpeningProtectedApi() throws Exception {
        org.junit.jupiter.api.Assumptions.assumeTrue(
                new org.springframework.core.io.ClassPathResource("static/index.html").exists(),
                "React resources are included by the azure Maven profile after the frontend build.");
        HttpResponse<String> home = get("/", null);
        assertThat(home.statusCode()).isEqualTo(200);
        assertThat(home.headers().firstValue("content-type").orElse("")).contains("text/html");
        assertThat(home.body()).contains("<div id=\"root\"></div>");
        for (String path : java.util.List.of("/catalog", "/login", "/register", "/app/configurations",
                "/catalog/example", "/app/configurations/example/edit", "/admin/configurations")) {
            HttpResponse<String> page = get(path, null);
            assertThat(page.statusCode()).as(path).isEqualTo(200);
            assertThat(page.body()).as(path).isEqualTo(home.body());
        }
        Matcher asset = Pattern.compile("src=\"([^\"]+\\.js)\"").matcher(home.body());
        assertThat(asset.find()).isTrue();
        assertThat(get(asset.group(1), null).statusCode()).isEqualTo(200);
        assertThat(get("/assets/missing.js", null).statusCode()).isEqualTo(404);
        assertThat(get("/api/v1/auth/me", null).statusCode()).isEqualTo(401);
    }

    @Test
    void catalogPricesAndSuppliersAreFilteredBeforePagination() throws Exception {
        String matching = get("/api/v1/components?category=CPU&supplier=TechTurgus%20Demo&minPrice=320&maxPrice=340", null).body();
        assertThat(matching).contains("\"totalElements\":1", "Ryzen 7", "\"priceEur\":329.50", "\"offerCount\":1");
        assertThat(get("/api/v1/components?category=CPU&supplier=TechTurgus%20Demo&maxPrice=320", null).body())
                .contains("\"totalElements\":0");
        assertThat(get("/api/v1/components?category=GPU&supplier=TechTurgus%20Demo&maxPrice=600", null).body())
                .contains("\"totalElements\":0");
        assertThat(get("/api/v1/components?supplier=TechTurgus%20Demo&size=1", null).body())
                .contains("\"totalElements\":6", "\"totalPages\":6", "\"next\"");
        assertThat(get("/api/v1/components/suppliers", null).body())
                .contains("BalticPC Demo", "TechTurgus Demo", "Kompiuteka Demo");
        assertThat(get("/api/v1/components?minPrice=200&maxPrice=100", null).statusCode()).isEqualTo(400);
        assertThat(get("/api/v1/components?minPrice=-1", null).statusCode()).isEqualTo(400);
    }

    @Test
    void longDescriptionsReturnFieldErrorsForBothResources() throws Exception {
        String editor = accessToken(post("/api/v1/auth/login",
                "{\"email\":\"redaktorius@example.lt\",\"password\":\"Password1\"}", null, null).body());
        String description = "a".repeat(1001);
        HttpResponse<String> component = post("/api/v1/components",
                "{\"name\":\"Valid component\",\"category\":\"CPU\",\"manufacturer\":\"AMD\",\"model\":\"Test\",\"description\":\""
                        + description + "\"}", editor, null);
        HttpResponse<String> configuration = post("/api/v1/configurations",
                "{\"name\":\"Valid configuration\",\"budgetEur\":1200,\"usageType\":\"GAMING\",\"visibility\":\"PRIVATE\",\"description\":\""
                        + description + "\"}", editor, null);
        for (HttpResponse<String> response : java.util.List.of(component, configuration)) {
            assertThat(response.statusCode()).isEqualTo(400);
            assertThat(response.body()).contains("\"errors\"", "\"description\"", "1000 simbolių");
        }
    }

    @Test
    void migrationsPublicFilteringAndHalLinksWork() throws Exception {
        HttpResponse<String> health = get("/actuator/health", null);
        HttpResponse<String> components = get("/api/v1/components?size=2&sort=name,asc", null);
        HttpResponse<String> publicConfigurations = get("/api/v1/configurations?size=100", null);
        HttpResponse<String> privateConfiguration = get(
                "/api/v1/configurations/30000000-0000-0000-0000-000000000002", null);
        HttpResponse<String> openApi = get("/v3/api-docs", null);

        assertThat(health.statusCode()).isEqualTo(200);
        assertThat(health.body()).contains("\"status\":\"UP\"");
        assertThat(components.statusCode()).isEqualTo(200);
        assertThat(components.headers().firstValue("content-type").orElse("")).contains("application/hal+json");
        assertThat(components.body()).contains("\"totalElements\":26345", "\"self\"");
        assertThat(publicConfigurations.body()).contains("\"totalElements\":4");
        assertThat(privateConfiguration.statusCode()).isEqualTo(404);
        assertThat(openApi.statusCode()).isEqualTo(200);
        assertThat(openApi.body()).contains("\"bearerAuth\"", "\"ProblemDetail\"", "\"409\"");
    }

    @Test
    void buildcoresSnapshotIsImportedOnceAndExistingRelationsSurvive() {
        assertThat(jdbc.queryForObject("select count(*) from components where opendb_id is not null", Integer.class)).isEqualTo(26335);
        for (String table : java.util.List.of("cpu_components", "gpu_components", "motherboard_components", "ram_components",
                "storage_components", "psu_components", "case_components", "cooler_components")) {
            assertThat(jdbc.queryForObject("select count(*) from " + table, Integer.class)).isPositive();
        }
        assertThat(jdbc.queryForObject("select count(*) from configuration_components where component_id = '10000000-0000-0000-0000-000000000001'", Integer.class)).isPositive();
        assertThat(jdbc.queryForObject("select count(*) from offers where component_id = '10000000-0000-0000-0000-000000000001'", Integer.class)).isEqualTo(2);
        assertThat(flyway.migrate().migrationsExecuted).isZero();
        assertThat(jdbc.queryForObject("select count(*) from components where opendb_id is not null", Integer.class)).isEqualTo(26335);
    }

    @Test
    void categoryMetadataAndTypedFiltersWorkBeforePagination() throws Exception {
        for (String category : java.util.List.of("CPU", "GPU", "MOTHERBOARD", "RAM", "STORAGE", "PSU", "CASE", "COOLER")) {
            HttpResponse<String> metadata = get("/api/v1/components/categories/" + category + "/filters", null);
            assertThat(metadata.statusCode()).as(category).isEqualTo(200);
            assertThat(json.readTree(metadata.body()).get("fields").size()).isGreaterThan(3);
        }
        for (String query : java.util.List.of("category=GPU&minMemory=8&memoryType=GDDR6", "category=RAM&memoryType=DDR5&minCapacity=32",
                "category=MOTHERBOARD&socket=AM5&minMemorySlots=2", "category=STORAGE&storageType=SSD&nvme=true",
                "category=PSU&minWattage=750", "category=CASE&minMaxGpuLength=300", "category=COOLER&waterCooled=true")) {
            HttpResponse<String> response = get("/api/v1/components?" + query + "&size=2", null);
            assertThat(response.statusCode()).as(query).isEqualTo(200);
            assertThat(json.readTree(response.body()).get("page").get("totalElements").asInt()).as(query).isGreaterThan(2);
        }
        HttpResponse<String> cpus = get("/api/v1/components?category=CPU&socket=AM5&minCores=8&size=2", null);
        assertThat(cpus.statusCode()).isEqualTo(200);
        var body = json.readTree(cpus.body());
        assertThat(body.get("page").get("totalElements").asInt()).isGreaterThan(2);
        assertThat(body.get("_links").has("next")).isTrue();
        for (var cpu : body.get("_embedded").properties().iterator().next().getValue()) {
            assertThat(cpu.get("specifications").get("socket").asString()).isEqualTo("AM5");
            assertThat(cpu.get("specifications").get("cores").get("total").asInt()).isGreaterThanOrEqualTo(8);
            assertThat(cpu.get("source").get("license").asString()).isEqualTo("CC BY-NC-SA 4.0");
        }
        for (String query : java.util.List.of("category=CPU&minCores=16&maxCores=4", "category=CPU&minCores=abc",
                "category=CPU&minCores=-1", "category=GPU&socket=AM5", "category=STORAGE&nvme=maybe", "minCores=8")) {
            assertThat(get("/api/v1/components?" + query, null).statusCode()).as(query).isEqualTo(400);
        }
    }

    @Test
    void editorCanManageTypedSpecificationsAndInvalidNestedValuesAreRejected() throws Exception {
        String editor = accessToken(post("/api/v1/auth/login", "{\"email\":\"redaktorius@example.lt\",\"password\":\"Password1\"}", null, null).body());
        String payload = """
                {"name":"Typed test CPU","category":"CPU","manufacturer":"Test","model":"Typed-CPU",
                 "description":"Test processor","specifications":{"socket":"AM5","cores":{"total":8,"threads":16}}}
                """;
        HttpResponse<String> created = post("/api/v1/components", payload, editor, null);
        assertThat(created.statusCode()).isEqualTo(201);
        String id = json.readTree(created.body()).get("id").asString();
        try {
            assertThat(get("/api/v1/components/" + id, null).body()).contains("\"socket\":\"AM5\"", "\"threads\":16");
            assertThat(post("/api/v1/components", payload.replace("Typed-CPU", "Invalid-CPU").replace("\"total\":8", "\"total\":\"eight\""), editor, null).statusCode()).isEqualTo(400);
        } finally {
            assertThat(delete("/api/v1/components/" + id, editor).statusCode()).isEqualTo(204);
        }
    }

    @Test
    void memberCanLoginRefreshAndManageOwnConfiguration() throws Exception {
        HttpResponse<String> login = post("/api/v1/auth/login",
                "{\"email\":\"" + MEMBER_EMAIL + "\",\"password\":\"" + MEMBER_PASSWORD + "\"}", null, null);
        String token = accessToken(login.body());
        HttpResponse<String> ownPrivate = get(
                "/api/v1/configurations/30000000-0000-0000-0000-000000000002", token);
        HttpResponse<String> forbiddenCatalogWrite = post("/api/v1/components", """
                {"name":"Test component","category":"CPU","manufacturer":"Demo","model":"X1",
                 "description":"Only an authorization test","powerWatts":65}
                """, token, null);
        HttpResponse<String> created = post("/api/v1/configurations", """
                {"name":"Integracinis testas","description":"Laikina testinė komplektacija",
                 "budgetEur":1500,"usageType":"GAMING","visibility":"PRIVATE"}
                """, token, null);

        assertThat(login.statusCode()).isEqualTo(200);
        assertThat(login.headers().firstValue("set-cookie").orElse("")).contains("HttpOnly", "Path=/api/v1/auth");
        assertThat(ownPrivate.statusCode()).isEqualTo(200);
        assertThat(forbiddenCatalogWrite.statusCode()).isEqualTo(403);
        assertThat(forbiddenCatalogWrite.body()).contains("\"status\":403", "\"title\":\"Veiksmas neleidžiamas\"");
        assertThat(created.statusCode()).isEqualTo(201);
        String location = created.headers().firstValue("location").orElseThrow();

        HttpResponse<String> refreshed = post("/api/v1/auth/refresh", "{}", null, "http://localhost:5173");
        String refreshedToken = accessToken(refreshed.body());
        HttpResponse<String> deleted = delete(URI.create(location).getPath(), refreshedToken);

        assertThat(refreshed.statusCode()).isEqualTo(200);
        assertThat(refreshedToken).isNotEqualTo(token);
        assertThat(deleted.statusCode()).isEqualTo(204);
    }

    @Test
    void validatesQueriesAndThreeLevelHierarchy() throws Exception {
        HttpResponse<String> badPage = get("/api/v1/components?size=101", null);
        HttpResponse<String> validHierarchy = get("/api/v1/configurations/30000000-0000-0000-0000-000000000001"
                + "/components/10000000-0000-0000-0000-000000000001/offers", null);
        HttpResponse<String> wrongHierarchy = get("/api/v1/configurations/30000000-0000-0000-0000-000000000001"
                + "/components/10000000-0000-0000-0000-000000000002/offers", null);
        HttpResponse<String> summary = get("/api/v1/configurations/30000000-0000-0000-0000-000000000001/summary", null);

        assertThat(badPage.statusCode()).isEqualTo(400);
        assertThat(badPage.body()).contains("\"title\":\"Netinkama užklausa\"");
        assertThat(validHierarchy.statusCode()).isEqualTo(200);
        assertThat(validHierarchy.body()).contains("BalticPC Demo", "TechTurgus Demo");
        assertThat(wrongHierarchy.statusCode()).isEqualTo(404);
        assertThat(summary.statusCode()).isEqualTo(200);
        assertThat(summary.body()).contains("\"totalLowestPriceEur\"", "\"withinBudget\"", "\"components\"");

        HttpResponse<String> wrongOrigin = post("/api/v1/auth/refresh", "{}", null, "https://evil.example");
        assertThat(wrongOrigin.statusCode()).isEqualTo(403);
        assertThat(wrongOrigin.body()).contains("\"status\":403", "Užklausos kilmė neleidžiama");
    }

    private HttpResponse<String> get(String path, String bearer) throws Exception {
        HttpRequest.Builder request = HttpRequest.newBuilder(uri(path)).GET();
        if (bearer != null) request.header("Authorization", "Bearer " + bearer);
        return client.send(request.build(), HttpResponse.BodyHandlers.ofString());
    }

    private HttpResponse<String> post(String path, String json, String bearer, String origin) throws Exception {
        HttpRequest.Builder request = HttpRequest.newBuilder(uri(path))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json));
        if (bearer != null) request.header("Authorization", "Bearer " + bearer);
        if (origin != null) request.header("Origin", origin);
        return client.send(request.build(), HttpResponse.BodyHandlers.ofString());
    }

    private HttpResponse<String> delete(String path, String bearer) throws Exception {
        return client.send(HttpRequest.newBuilder(uri(path))
                .header("Authorization", "Bearer " + bearer)
                .DELETE().build(), HttpResponse.BodyHandlers.ofString());
    }

    private URI uri(String path) {
        return URI.create("http://localhost:" + port + path);
    }

    private static String accessToken(String body) {
        Matcher matcher = ACCESS_TOKEN.matcher(body);
        assertThat(matcher.find()).as("atsakyme yra access tokenas").isTrue();
        return matcher.group(1);
    }
}
