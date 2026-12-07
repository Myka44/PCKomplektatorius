import { useForm, useWatch } from 'react-hook-form'
import { useState } from 'react'
import { useQuery } from '@tanstack/react-query'
import { api } from '../api/client'
import { specificationValue, withSpecification } from '../api/specifications'
import { Modal } from './Modal'
import type { CatalogMetadata, Component, ComponentCategory } from '../types'
import { categoryLabels } from '../types'

export interface ComponentFormValues {
  name: string
  category: ComponentCategory
  manufacturer: string
  model: string
  description: string
  powerWatts: number | null
  specifications?: Record<string, unknown>
}

export function ComponentFormModal({ initial, category, pending, onClose, onSubmit }: {
  initial?: Component
  category?: ComponentCategory
  pending: boolean
  onClose: () => void
  onSubmit: (values: ComponentFormValues) => Promise<void>
}) {
  const { register, handleSubmit, control, formState: { errors } } = useForm<ComponentFormValues>({
    mode: 'onChange',
    defaultValues: initial ?? { category: category ?? 'CPU', powerWatts: null },
  })
  const [specifications, setSpecifications] = useState<Record<string, unknown>>(initial?.specifications ?? {})
  const selectedCategory = useWatch({ control, name: 'category' })
  const metadata = useQuery({ queryKey: ['catalog-metadata', selectedCategory],
    queryFn: async () => (await api.get<CatalogMetadata>(`/components/categories/${selectedCategory}/filters`)).data })
  const description = useWatch({ control, name: 'description', defaultValue: initial?.description ?? '' })
  return <Modal title={initial ? 'Redaguoti komponentą' : 'Naujas komponentas'} onClose={onClose}>
    <form className="form" onSubmit={handleSubmit((values) => onSubmit({ ...values, specifications }))}>
      <label>Pavadinimas<input aria-invalid={!!errors.name}
        aria-describedby={errors.name ? 'component-name-error' : undefined}
        {...register('name', {
          required: 'Įveskite pavadinimą.',
          validate: (value) => value.trim().length > 0 || 'Pavadinimas negali būti sudarytas tik iš tarpų.',
          maxLength: { value: 512, message: 'Pavadinimas negali viršyti 512 simbolių.' },
        })} />
        {errors.name && <span id="component-name-error" className="field-error" role="alert">{errors.name.message}</span>}</label>
      <div className="form__row"><label>Kategorija<select {...register('category', { onChange: () => setSpecifications({}) })} aria-readonly={!!initial}>
        {Object.entries(categoryLabels).filter(([value]) => !initial || value === initial.category).map(([value, label]) => <option value={value} key={value}>{label}</option>)}
      </select></label><label>Galia, W<input type="number" min="0" max="2000"
        {...register('powerWatts', { setValueAs: (value) => value === '' ? null : Number(value) })} /></label></div>
      <div className="form__row"><label>Gamintojas<input {...register('manufacturer', { required: true, maxLength: 120 })} /></label>
        <label>Modelis<input {...register('model', { required: true, maxLength: 512 })} /></label></div>
      {metadata.data && <fieldset className="specification-form"><legend>Techninės specifikacijos</legend>
        <p className="muted">Nežinomas reikšmes palikite tuščias.</p>
        <div className="specification-form__fields">{metadata.data.fields.map((field) => {
          const value = specificationValue(specifications, field.path)
          const change = (next: unknown) => setSpecifications((current) => withSpecification(current, field.path, next))
          return <label key={field.key}>{field.label}{field.unit ? `, ${field.unit}` : ''}
            {field.kind === 'boolean' ? <select value={value == null ? '' : String(value)} onChange={(event) => change(event.target.value === '' ? null : event.target.value === 'true')}>
              <option value="">Nenurodyta</option><option value="true">Taip</option><option value="false">Ne</option></select>
              : <input type={field.kind === 'number' ? 'number' : 'text'} min={field.kind === 'number' ? 0 : undefined} step="any"
                value={value == null ? '' : String(value)} onChange={(event) => change(event.target.value === '' ? null : field.kind === 'number' ? Number(event.target.value) : event.target.value)} />}
          </label>
        })}</div></fieldset>}
      <div><label htmlFor="component-description">Aprašymas</label>
        <textarea id="component-description" rows={4} aria-invalid={!!errors.description}
          aria-describedby="component-description-count component-description-error"
          {...register('description', { required: 'Įveskite aprašymą.',
            maxLength: { value: 1000, message: 'Aprašymas negali viršyti 1000 simbolių.' } })} />
        <small id="component-description-count" className={`character-count${description.length > 1000 ? ' negative' : ''}`}>
          {description.length} / 1000 simbolių</small>
        {errors.description && <span id="component-description-error" className="field-error" role="alert">{errors.description.message}</span>}
      </div>
      <div className="form__actions"><button type="button" className="button button--ghost" onClick={onClose}>Atšaukti</button>
        <button type="submit" className="button" disabled={pending}>{pending ? 'Saugoma…' : 'Išsaugoti'}</button></div>
    </form>
  </Modal>
}

