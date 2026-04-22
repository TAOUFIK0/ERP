export interface LoginCredentials {
  username: string
  password: string
}

export interface LoginResponse {
  token: string
  username: string
  email: string
  role: string
}

export const authService = {
  login: async (credentials: LoginCredentials): Promise<LoginResponse> => {
    // Simulation pour développement sans backend
    const validUsers = {
      'admin': { password: 'admin123', role: 'ADMIN', email: 'admin@erp.com' },
      'manager': { password: 'manager123', role: 'MANAGER', email: 'manager@erp.com' },
      'user': { password: 'user123', role: 'USER', email: 'user@erp.com' },
    }
    
    const user = validUsers[credentials.username as keyof typeof validUsers]
    
    if (user && user.password === credentials.password) {
      return {
        token: `fake-jwt-token-${credentials.username}`,
        username: credentials.username,
        email: user.email,
        role: user.role
      }
    }
    
    throw new Error('Nom d\'utilisateur ou mot de passe incorrect')
  },

  refreshToken: async (): Promise<LoginResponse> => {
    // Simulation pour développement
    return {
      token: 'fake-refreshed-token',
      username: 'admin',
      email: 'admin@erp.com',
      role: 'ADMIN'
    }
  },
}
