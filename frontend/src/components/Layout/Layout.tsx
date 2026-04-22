import React from 'react'

interface LayoutProps {
  children: React.ReactNode
}

const Layout: React.FC<LayoutProps> = ({ children }) => {
  return (
    <div style={{ display: 'flex', minHeight: '100vh' }}>
      {/* Sidebar */}
      <aside style={{
        width: '250px',
        backgroundColor: '#1976d2',
        color: 'white',
        padding: '1rem'
      }}>
        <h2 style={{ margin: '0 0 2rem 0', textAlign: 'center' }}>ERP System</h2>
        <nav>
          <ul style={{ listStyle: 'none', padding: 0, margin: 0 }}>
            <li style={{ marginBottom: '0.5rem' }}>
              <a href="/dashboard" style={{ 
                color: 'white', 
                textDecoration: 'none',
                display: 'block',
                padding: '0.75rem',
                borderRadius: '4px',
                backgroundColor: 'rgba(255,255,255,0.1)'
              }}>
                📊 Tableau de bord
              </a>
            </li>
            <li style={{ marginBottom: '0.5rem' }}>
              <a href="/products" style={{ 
                color: 'white', 
                textDecoration: 'none',
                display: 'block',
                padding: '0.75rem',
                borderRadius: '4px'
              }}>
                📦 Produits
              </a>
            </li>
            <li style={{ marginBottom: '0.5rem' }}>
              <a href="/customers" style={{ 
                color: 'white', 
                textDecoration: 'none',
                display: 'block',
                padding: '0.75rem',
                borderRadius: '4px'
              }}>
                👥 Clients
              </a>
            </li>
            <li style={{ marginBottom: '0.5rem' }}>
              <a href="/invoices" style={{ 
                color: 'white', 
                textDecoration: 'none',
                display: 'block',
                padding: '0.75rem',
                borderRadius: '4px'
              }}>
                🧾 Factures
              </a>
            </li>
            <li style={{ marginBottom: '0.5rem' }}>
              <a href="/reports" style={{ 
                color: 'white', 
                textDecoration: 'none',
                display: 'block',
                padding: '0.75rem',
                borderRadius: '4px'
              }}>
                📈 Rapports
              </a>
            </li>
          </ul>
        </nav>
        
        <div style={{ 
          position: 'absolute', 
          bottom: '1rem', 
          left: '1rem', 
          right: '1rem' 
        }}>
          <button style={{
            width: '100%',
            padding: '0.75rem',
            backgroundColor: 'rgba(255,255,255,0.1)',
            color: 'white',
            border: 'none',
            borderRadius: '4px',
            cursor: 'pointer'
          }}>
            🚪 Déconnexion
          </button>
        </div>
      </aside>
      
      {/* Main content */}
      <main style={{ flex: 1, backgroundColor: '#f5f5f5' }}>
        {children}
      </main>
    </div>
  )
}

export default Layout
