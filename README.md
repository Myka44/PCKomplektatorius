# PC Komplektatorius

Lietuviška kompiuterių komplektacijų kūrimo ir valdymo sistema su mockintais tiekėjų pasiūlymais. Projektą sudaro Spring Boot REST API, React SPA ir PostgreSQL duomenų bazė.

Diegimas į Azure App Service su bendru React ir Spring Boot JAR aprašytas [Azure instrukcijoje](docs/AZURE.md).

## Kas realizuota

- Trys pagrindiniai objektai ir hierarchija `Configuration M:N Component 1:N Offer`.
- Visi 15 bazinių CRUD/LIST metodų, trijų lygių hierarchinis endpointas ir komplektacijos suvestinė.
- Puslapiavimas, filtrai, ribojamas rūšiavimas ir HAL hypermedia nuorodos.
- `MEMBER`, `EDITOR`, `ADMIN` rolės bei anoniminė svečio prieiga.
- HS256 JWT access tokenas ir DB maiša saugomas rotuojamas opaque refresh tokenas.
- Vienodas RFC 9457 `ProblemDetail` klaidų formatas, validacija ir prasmingi HTTP kodai.
- Flyway schema, indeksai ir prasmingi demonstraciniai duomenys.
- Responsive React sąsaja, konstruktorius, modalai, toast, skeleton, filtrai ir rolėmis apsaugoti maršrutai.
- Swagger UI, Postman kolekcija, Testcontainers integraciniai ir Vitest UI testai.

## Reikalavimai

- Java 21 (IntelliJ gali naudoti atsisiųstą JDK 21).
- Docker Desktop.
- Node.js 22+ ir npm.

Maven atskirai diegti nereikia – `backend` kataloge yra Maven Wrapper.

## Paleidimas lokaliai

1. Nukopijuokite `.env.example` į `.env` ir pakeiskite `POSTGRES_PASSWORD`, `DATABASE_PASSWORD` bei `JWT_SECRET`. JWT paslaptis privalo būti standartiniu Base64 užkoduoti bent 32 atsitiktiniai baitai (ne paprastas tekstas). PowerShell sugeneruokite reikšmę:

   ```powershell
   $jwtKeyBytes = New-Object byte[] 32
   $jwtKeyGenerator = [System.Security.Cryptography.RandomNumberGenerator]::Create()
   $jwtKeyGenerator.GetBytes($jwtKeyBytes)
   $jwtKeyGenerator.Dispose()
   [Convert]::ToBase64String($jwtKeyBytes)
   ```

   Gautą reikšmę laikykite paslaptyje. Šiame projekte `application.yml` aiškiai importuoja `.env` iš darbinio arba jo tėvinio katalogo. Kintamuosius taip pat galima nustatyti IntelliJ Run Configuration arba terminalo aplinkoje. Azure naudokite Web App aplinkos kintamuosius. Docker Compose `.env` skaito atskirai.
2. Paleiskite PostgreSQL:

   Jeigu `5432` prievadą naudoja kita PostgreSQL instancija, `.env` faile nustatykite
   `POSTGRES_PORT=5433` ir `DATABASE_PORT=5433`. Docker konteinerio viduje DB ir toliau
   naudoja `5432`, o API iš kompiuterio jungiasi per `5433`.

   ```powershell
   docker compose up -d postgres
   ```

3. Kitame terminale paleiskite API:

   ```powershell
   cd backend
   .\mvnw.cmd spring-boot:run
   ```

4. Dar kitame terminale paleiskite SPA:

   ```powershell
   cd frontend
   npm install
   npm run dev
   ```

Atverkite `http://localhost:5173`. Swagger UI pasiekiamas per `http://localhost:8080/swagger-ui.html`, health – per `http://localhost:8080/actuator/health`.

Vite proxy lokaliai persiunčia `/api` užklausas į `localhost:8080`, todėl refresh slapukas veikia su `SameSite=Lax`.

## Demonstracinės paskyros

Visų paskyrų slaptažodis – `Password1`.

| Rolė | El. paštas |
|---|---|
| MEMBER | `narys@example.lt` |
| EDITOR | `redaktorius@example.lt` |
| ADMIN | `admin@example.lt` |

Tiekėjai „BalticPC Demo“, „TechTurgus Demo“ ir „Kompiuteka Demo“ yra išgalvoti. Svetainė nenaudoja scraping ir negauna realių kainų.

## IntelliJ IDEA

1. `File → Open` pasirinkite `backend/pom.xml` ir atverkite kaip projektą.
2. `Project SDK` nustatykite į JDK 21, o Maven runner – į projekto Wrapper.
3. `Run/Debug Configurations` sukurkite Spring Boot konfigūraciją klasei `lt.komplektatorius.PcBuilderApplication`.
4. Į environment variables įrašykite `.env.example` nurodytas reikšmes. Prieš startą turi veikti PostgreSQL konteineris.
5. Frontend galite paleisti IntelliJ npm konfigūracija, kurios command `run`, script `dev`, package.json – `frontend/package.json`.

## Testai ir build

```powershell
cd backend
.\mvnw.cmd verify

cd ..\frontend
npm run lint
npm test
npm run build
```

Backend integraciniai testai automatiškai sukuria izoliuotą PostgreSQL 17 Testcontainers konteinerį, todėl jiems turi veikti Docker.

## API santrauka

Visi API keliai prasideda `/api/v1`:

- `/configurations` – komplektacijų CRUD ir sąrašas;
- `/components` – komponentų CRUD ir sąrašas;
- `/components/{componentId}/offers`, `/offers/{id}` – pasiūlymų CRUD ir sąrašas;
- `/configurations/{configurationId}/components/{componentId}` – susiejimas ir atsiejimas;
- `/configurations/{configurationId}/components/{componentId}/offers` – trijų objektų hierarchinis metodas;
- `/configurations/{id}/summary` – kelių esybių kainos suvestinė;
- `/auth/register`, `/auth/login`, `/auth/refresh`, `/auth/logout`, `/auth/me` – autentifikacija.

Pilną vykdomą metodų rinkinį rasite [Postman kolekcijoje](postman/PC-Builder.postman_collection.json).

## Projekto ataskaita

[Projekto ataskaita Word formatu](docs/MažeikisMykolas_Projekto_ataskaita_wireframe.docx) parengta LAB0 dokumento kopijoje. Joje pateikti funkciniai reikalavimai, Azure diegimo diagrama, trijų langų wireframe’ai ir realizacijos ekranvaizdžiai, API panaudojimo pavyzdžiai bei išvados.

[OpenAPI specifikacija](api-spec.yaml) aprašo visas 26 API operacijas, jų parametrus, duomenų schemas, atsako kodus ir pavyzdžius. Jei saugykla privati, ataskaitą ir specifikacijos failą galima pateikti Moodle.

## BuildCores komponentų katalogas

Pridėta 26 335 komponentų iš [BuildCores OpenDB](https://github.com/buildcores/buildcores-open-db), šaltinio commit `27c13fcab0b8b02a2c62c79c57648c5874ffa201`. Integruojamos aštuonios šio projekto komponentų kategorijos: CPU, GPU, pagrindinės plokštės, RAM, kaupikliai, PSU, korpusai ir procesorių aušintuvai. Kiti OpenDB produktai (monitoriai, nešiojamieji kompiuteriai, periferija ir kt.) neimportuojami.

Duomenų kopija, jos kontrolinė suma, originalios JSON schemos, licencija ir kilmės informacija yra `backend/src/main/resources/catalog/buildcores/`. Įrašai sujungti į `components.jsonl.gz`; interneto ryšys importui ir aplikacijos veikimui nereikalingas. `manifest.json` nurodo kiekvienos kategorijos įrašų skaičių ir laukų atvaizdavimą.

### Duomenų modelis ir migracijos

`Component` yra bendra abstrakti JPA esybė. `component/details/` pakete yra `CpuComponent`, `GpuComponent`, `MotherboardComponent`, `RamComponent`, `StorageComponent`, `PsuComponent`, `CaseComponent` ir `CoolerComponent`. Naudojama `JOINED` paveldėjimo strategija: bendri laukai saugomi `components`, o kiekvieno tipo specifikacijos – atskiroje lentelėje su tuo pačiu ID. Tai komponentų potipiai; komplektacijų ir pasiūlymų ryšiai tebesiremia bendru komponento ID.

Kiekvienas potipis turi visus savo šaltinio schemos specifikacijų laukus. Skaliarinės reikšmės turi atitinkamus Java ir SQL tipus; įdėtos struktūros, jungčių sąrašai ir masyvai saugomi JSONB laukuose. Pavyzdžiui, CPU turi `socket`, `series`, `cores`, `clocks`, `cache`, o GPU – `chipset`, `memory`, `memoryType`, `length`, `powerConnectors` ir kitus laukus. Bendra dalis išsaugo šaltinio metaduomenis, produktų identifikatorius, gamintojo informaciją, OpenDB ID ir šaltinio commit.

- `V4__component_type_specifications.sql` išplečia schemą ir esamiems komponentams sukuria atitinkamo potipio eilutes. Esamų komplektacijų, naudotojų ir pasiūlymų netrina.
- `V5__import_buildcores_snapshot.java` vieną kartą importuoja prisegtą kopiją JDBC paketais Flyway transakcijoje. Pakartotinai startuojant jau įvykdytas importas nebekartojamas.
- Importuoti įrašai atskiriami pagal OpenDB UUID; vienodas pavadinimas nereiškia to paties produkto. Vietoje kuriamiems komponentams išlieka gamintojo, modelio ir kategorijos unikalumo tikrinimas. Pavadinimo bei modelio riba padidinta iki 512 simbolių, kad šaltinio duomenys nebūtų nukerpami.

**Norint naudoti integraciją, pakanka iš naujo paleisti backend su esama PostgreSQL duomenų baze ir frontend.** Flyway automatiškai pritaikys tik naujas migracijas. Nereikia trinti Docker volume, kurti naujos DB ar rankiniu būdu leisti SQL. Pirmasis paleidimas trunka ilgiau dėl importo. Azure aplinkai reikia įprastai surinkti ir įdiegti naują JAR; šie pakeitimai automatiškai į Azure nesiunčiami.

### Katalogo puslapiai ir filtrai

- `/catalog/cpu` – lizdas, serija, branduolių ir gijų skaičius, boost dažnis.
- `/catalog/gpu` – lusto gamintojas, lustas, vaizdo atminties talpa bei tipas, ilgis.
- `/catalog/motherboard` – lizdas, lustų rinkinys, formatas, atminties tipas, RAM lizdų skaičius.
- `/catalog/ram` – atminties tipas, talpa, greitis, CAS delsa, formatas.
- `/catalog/storage` – kaupiklio tipas, talpa, formatas, sąsaja, NVMe.
- `/catalog/psu` – galia, efektyvumas, moduliškumas, formatas, ilgis.
- `/catalog/case` – formatas, didžiausias GPU ilgis ir aušintuvo aukštis, šoninis skydelis, tūris.
- `/catalog/cooler` – aušinimas skysčiu, aukštis, radiatoriaus ir ventiliatoriaus dydis, triukšmas.

`/catalog` paliktas bendram katalogui, o `/catalog/{uuid}` – komponento informacijai ir visoms jo specifikacijoms. Rezultatų lentelės stulpeliai priklauso nuo tipo. Formose galima keisti pagrindines tipo specifikacijas, išsaugant likusius įdėtus laukus; jau sukurto komponento tipo keisti negalima. Konstruktoriaus katalogas turi paiešką, kategorijos pasirinkimą ir puslapiavimą, todėl galima pasiekti visą katalogą.

Katalogo API lieka `GET /api/v1/components`; būtinas atitinkamas `category`, kai naudojami tipo filtrai. Pavyzdžiui:

```text
/api/v1/components?category=CPU&socket=AM5&minCores=8&page=0&size=20
/api/v1/components?category=RAM&memoryType=DDR5&minCapacity=32
/api/v1/components?category=STORAGE&storageType=SSD&nvme=true
```

`GET /api/v1/components/categories/{category}/filters` pateikia to tipo filtrų aprašus ir realias pasirinkimų reikšmes iš DB. Šiomis reikšmėmis naudojasi frontend; bendras aprašas yra `catalog/definitions.json`. Skaitiniams laukams taikomi `min...` ir `max...` parametrai. Nežinomas ar kitam tipui priklausantis filtras ir netinkamas intervalas grąžina 400. Filtravimas atliekamas prieš puslapiavimą. Nežinoma specifikacija lieka `null` / nepateikta ir nelaikoma nuliu.

### Kainos ir licencija

BuildCores importas kainų ir tikrų pardavėjų pasiūlymų nesukuria. Esami 20 demonstracinių pasiūlymų išlieka; importuotiems komponentams be pasiūlymų rodoma „Nėra pasiūlymų“. PSU `wattage` yra šaltinio galia, todėl neprilyginama komponento vartojamai `powerWatts` galiai.

Duomenų kopija naudojama pagal **CC BY-NC-SA 4.0**. Licencijos tekstas ir šaltinio pranešimas saugomi kartu su duomenimis; nuorodos pateiktos svetainės apačioje ir importuoto komponento puslapyje. Pritaikymai: duomenys sujungti į kopiją, laukų pavadinimai susieti su JPA/SQL, išvesti bendri katalogo laukai ir CPU/GPU TDP. Šios duomenų kopijos licencija netaikoma automatiškai projekto programiniam kodui. Komerciniam licencijuojamų duomenų naudojimui reikia atskiro teisių turėtojų leidimo; trečiųjų šalių paveikslėliai neimportuojami.

## Render diegimas

`render.yaml` aprašo Docker backend, statinį frontend ir PostgreSQL Frankfurto regione. Kuriant Blueprint reikia įvesti dvi `sync: false` reikšmes:

- `APP_ALLOWED_ORIGIN` – pilnas frontend origin, pvz. `https://pc-builder-web.onrender.com`;
- `VITE_API_BASE_URL` – pilnas API prefiksas, pvz. `https://pc-builder-api.onrender.com/api/v1`.

`JWT_SECRET` Render nustatykite rankiniu būdu: naudokite aukščiau aprašytu būdu sugeneruotą Base64 paslaptį. Produkcijoje refresh slapukas nustatytas kaip `Secure; SameSite=None`.

## Projekto struktūra

```text
backend/   Spring Boot API, migracijos ir testai
frontend/  React/Vite SPA ir testai
postman/   API kolekcija bei lokali aplinka
compose.yaml
render.yaml
```
