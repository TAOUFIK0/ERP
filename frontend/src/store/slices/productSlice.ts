import { createSlice, createAsyncThunk } from '@reduxjs/toolkit'

export interface Product {
  id: number
  name: string
  description?: string
  sku: string
  price: number
  stockQuantity: number
  minStockThreshold?: number
  category?: string
  supplier?: string
  active: boolean
}

export interface ProductState {
  items: Product[]
  isLoading: boolean
  error: string | null
  totalPages: number
  currentPage: number
}

const initialState: ProductState = {
  items: [],
  isLoading: false,
  error: null,
  totalPages: 0,
  currentPage: 0,
}

// Async thunks (à implémenter avec les services API)
export const fetchProducts = createAsyncThunk(
  'products/fetchProducts',
  async (params: { page?: number; size?: number } = {}) => {
    // TODO: Implémenter avec le service API
    return { content: [], totalPages: 0, number: 0 }
  }
)

const productSlice = createSlice({
  name: 'products',
  initialState,
  reducers: {
    clearError: (state) => {
      state.error = null
    },
  },
  extraReducers: (builder) => {
    builder
      .addCase(fetchProducts.pending, (state) => {
        state.isLoading = true
        state.error = null
      })
      .addCase(fetchProducts.fulfilled, (state, action) => {
        state.isLoading = false
        state.items = action.payload.content
        state.totalPages = action.payload.totalPages
        state.currentPage = action.payload.number
      })
      .addCase(fetchProducts.rejected, (state, action) => {
        state.isLoading = false
        state.error = action.error.message || 'Erreur lors du chargement des produits'
      })
  },
})

export const { clearError } = productSlice.actions
export default productSlice.reducer
