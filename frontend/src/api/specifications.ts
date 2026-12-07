export function specificationValue(specifications: Record<string, unknown> | undefined, path: string): unknown {
  return path.split('.').reduce<unknown>((value, key) => value && typeof value === 'object'
    ? (value as Record<string, unknown>)[key] : undefined, specifications)
}

export function specificationText(value: unknown, unit = ''): string {
  if (value == null || value === '') return '—'
  if (typeof value === 'boolean') return value ? 'Taip' : 'Ne'
  if (Array.isArray(value)) return value.length ? value.map((item) => specificationText(item)).join(', ') : '—'
  if (typeof value === 'object') return Object.entries(value as Record<string, unknown>)
    .map(([key, item]) => `${key}: ${specificationText(item)}`).join('; ')
  return `${typeof value === 'number' ? value.toLocaleString('lt-LT') : String(value)}${unit ? ` ${unit}` : ''}`
}

export function withSpecification(specifications: Record<string, unknown>, path: string, value: unknown): Record<string, unknown> {
  const [key, ...rest] = path.split('.')
  if (rest.length === 0) return { ...specifications, [key]: value }
  const child = specifications[key]
  return { ...specifications, [key]: withSpecification(child && typeof child === 'object'
    ? child as Record<string, unknown> : {}, rest.join('.'), value) }
}
