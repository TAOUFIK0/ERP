import { createSlice } from '@reduxjs/toolkit'

export interface Customer {
  id: number
  name: string
  email?: string
  phone?: string
  address?: string
  city?: string
  postalCode?: string
  country?: string
  company?: string
  taxNumber?: string
  active: boolean
}

export interface CustomerState {
  items: Customer[]
  isLoading: boolean
  error: string | null
}

const initialState: CustomerState = {
  items: [],
  isLoading: false,
  error: null,
}

const customerSlice = createSlice({
  name: 'customers',
  initialState,
  reducers: {
    setCustomers: (state, action) => {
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

export const { setCustomers, setLoading, setError, clearError } = customerSlice.actions
export default customerSlice.reducer
