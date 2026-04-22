import { createSlice } from '@reduxjs/toolkit'

export interface Invoice {
  id: number
  invoiceNumber: string
  customer: {
    id: number
    name: string
  }
  invoiceDate: string
  dueDate?: string
  subtotal: number
  taxAmount: number
  totalAmount: number
  status: 'DRAFT' | 'SENT' | 'PAID' | 'OVERDUE' | 'CANCELLED'
  notes?: string
}

export interface InvoiceState {
  items: Invoice[]
  isLoading: boolean
  error: string | null
}

const initialState: InvoiceState = {
  items: [],
  isLoading: false,
  error: null,
}

const invoiceSlice = createSlice({
  name: 'invoices',
  initialState,
  reducers: {
    setInvoices: (state, action) => {
      state.items = action.payload
    },
    setLoading: (state, action) => {
      state.isLoading = action.payload
    },
    setError: (state, action) => {
      state.error = action.payload
    },
    clearError: (state) => {
      state.error = null
    },
  },
})

export const { setInvoices, setLoading, setError, clearError } = invoiceSlice.actions
export default invoiceSlice.reducer
