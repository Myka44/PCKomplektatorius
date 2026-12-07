import { QueryClient, QueryClientProvider } from '@tanstack/react-query'
import { cleanup, fireEvent, render, screen, waitFor, within } from '@testing-library/react'
import userEvent from '@testing-library/user-event'
import { MemoryRouter, Route, Routes } from 'react-router-dom'
import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest'
import { api } from '../api/client'
import { CatalogPage } from './CatalogPage'
import { catalogCategories, type ComponentCategory } from '../types'
import { ComponentFormModal } from '../components/ComponentFormModal'

vi.mock('../api/client', () => ({ api: { get: vi.fn() }, problemMessage: () => 'Nepavyko įkelti' }))
vi.mock('../auth/AuthContext', () => ({ useAuth: () => ({ hasRole: () => false }) }))
vi.mock('../components/Toast', () => ({ useToast: () => ({ showToast: vi.fn() }) }))

const fields = [{ key: 'socket', path: 'socket', label: 'Lizdas', kind: 'text', unit: '', options: ['AM5', 'AM4'] },
  { key: 'cores', path: 'cores.total', label: 'Branduoliai', kind: 'number', unit: '', options: [] }]
const component = { id: 'cpu-1', name: 'Ryzen', category: 'CPU' as const, manufacturer: 'AMD', model: '7700',
  description: 'Procesorius', powerWatts: 65, createdAt: '', updatedAt: '',
  specifications: { socket: 'AM5', cores: { total: 8, threads: 16 }, cache: { l3: 32 } } }

beforeEach(() => {
  vi.mocked(api.get).mockReset()
  vi.mocked(api.get).mockImplementation(async (url) => ({ data: String(url).endsWith('/filters')
    ? { category: 'CPU', title: 'Procesoriai', fields, manufacturers: ['AMD'] }
    : url === '/components/suppliers' ? [] : { _embedded: { components: [component] }, _links: {},
      page: { number: 0, size: 5, totalElements: 790, totalPages: 158 } } }))
})
afterEach(cleanup)

function renderCategory(category: ComponentCategory) {
  const client = new QueryClient({ defaultOptions: { queries: { retry: false } } })
  const slug = catalogCategories.find((item) => item.category === category)!.slug
  return render(<QueryClientProvider client={client}><MemoryRouter initialEntries={[`/catalog/${slug}?page=2`]}>
    <Routes><Route path="/catalog/:type" element={<CatalogPage category={category} />} /></Routes>
  </MemoryRouter></QueryClientProvider>)
}

describe('Atskiri komponentų katalogai', () => {
  it.each(catalogCategories)('$title puslapis užklausia tik savo kategoriją', async ({ category, title }) => {
    renderCategory(category)
    expect(await screen.findByRole('heading', { name: title })).toBeInTheDocument()
    await waitFor(() => expect(api.get).toHaveBeenCalledWith('/components', { params: expect.objectContaining({ category, page: 2 }) }))
    expect(screen.getByRole('navigation', { name: 'Komponentų katalogai' }).querySelectorAll('a')).toHaveLength(9)
  })

  it('taiko specifikacijų filtrus ir išvalydamas palieka puslapio kategoriją', async () => {
    renderCategory('CPU')
    await screen.findByRole('option', { name: 'AM5' })
    await userEvent.selectOptions(screen.getByLabelText('Lizdas'), 'AM5')
    fireEvent.change(screen.getByLabelText('Branduoliai nuo'), { target: { value: '8' } })
    await userEvent.click(screen.getByRole('button', { name: 'Taikyti filtrus' }))
    await waitFor(() => expect(api.get).toHaveBeenCalledWith('/components', { params: expect.objectContaining({ category: 'CPU', socket: 'AM5', minCores: '8', page: 0 }) }))
    const table = screen.getByRole('table')
    expect(within(table).getByRole('columnheader', { name: 'Lizdas' })).toBeInTheDocument()
    expect(within(table).getByText('AM5')).toBeInTheDocument()
    await userEvent.click(screen.getByRole('button', { name: 'Išvalyti' }))
    await waitFor(() => expect(api.get).toHaveBeenLastCalledWith('/components', { params: expect.objectContaining({ category: 'CPU', socket: undefined, minCores: undefined }) }))
  })

  it('redaguojant išsaugo nepakeistas įdėtas specifikacijas', async () => {
    const submit = vi.fn().mockResolvedValue(undefined)
    const client = new QueryClient()
    render(<QueryClientProvider client={client}><ComponentFormModal initial={component} pending={false} onClose={() => undefined} onSubmit={submit} /></QueryClientProvider>)
    const cores = await screen.findByLabelText('Branduoliai')
    fireEvent.change(cores, { target: { value: '12' } })
    await userEvent.click(screen.getByRole('button', { name: 'Išsaugoti' }))
    await waitFor(() => expect(submit).toHaveBeenCalledWith(expect.objectContaining({
      specifications: { socket: 'AM5', cores: { total: 12, threads: 16 }, cache: { l3: 32 } },
    })))
  })
})
