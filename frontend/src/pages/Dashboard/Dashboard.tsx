import React from 'react'

const Dashboard: React.FC = () => {
  return (
    <div style={{ padding: '2rem' }}>
      <h1>Tableau de Bord ERP</h1>
      
      <div style={{ 
        display: 'grid', 
        gridTemplateColumns: 'repeat(auto-fit, minmax(250px, 1fr))',
        gap: '1rem',
        marginTop: '2rem'
      }}>
        <div style={{
          backgroundColor: 'white',
          padding: '1.5rem',
          borderRadius: '8px',
          boxShadow: '0 2px 4px rgba(0,0,0,0.1)'
        }}>
          <h3 style={{ margin: '0 0 0.5rem 0', color: '#1976d2' }}>Produits</h3>
          <p style={{ fontSize: '2rem', margin: '0', fontWeight: 'bold' }}>125</p>
          <p style={{ margin: '0.5rem 0 0 0', color: '#666' }}>Total en stock</p>
        </div>
        
        <div style={{
          backgroundColor: 'white',
          padding: '1.5rem',
          borderRadius: '8px',
          boxShadow: '0 2px 4px rgba(0,0,0,0.1)'
        }}>
          <h3 style={{ margin: '0 0 0.5rem 0', color: '#1976d2' }}>Clients</h3>
          <p style={{ fontSize: '2rem', margin: '0', fontWeight: 'bold' }}>45</p>
          <p style={{ margin: '0.5rem 0 0 0', color: '#666' }}>Clients actifs</p>
        </div>
        
        <div style={{
          backgroundColor: 'white',
          padding: '1.5rem',
          borderRadius: '8px',
          boxShadow: '0 2px 4px rgba(0,0,0,0.1)'
        }}>
          <h3 style={{ margin: '0 0 0.5rem 0', color: '#1976d2' }}>Factures</h3>
          <p style={{ fontSize: '2rem', margin: '0', fontWeight: 'bold' }}>€15,420</p>
          <p style={{ margin: '0.5rem 0 0 0', color: '#666' }}>Chiffre d'affaires</p>
        </div>
        
        <div style={{
          backgroundColor: 'white',
          padding: '1.5rem',
          borderRadius: '8px',
          boxShadow: '0 2px 4px rgba(0,0,0,0.1)'
        }}>
          <h3 style={{ margin: '0 0 0.5rem 0', color: '#dc004e' }}>Alertes</h3>
          <p style={{ fontSize: '2rem', margin: '0', fontWeight: 'bold' }}>3</p>
          <p style={{ margin: '0.5rem 0 0 0', color: '#666' }}>Stock faible</p>
        </div>
      </div>
      
      <div style={{ marginTop: '2rem' }}>
        <h2>Activités récentes</h2>
        <div style={{
          backgroundColor: 'white',
          padding: '1.5rem',
          borderRadius: '8px',
          boxShadow: '0 2px 4px rgba(0,0,0,0.1)'
        }}>
          <ul style={{ listStyle: 'none', padding: 0, margin: 0 }}>
            <li style={{ padding: '0.75rem 0', borderBottom: '1px solid #eee' }}>
              ✅ Nouvelle commande de TechCorp Solutions
            </li>
            <li style={{ padding: '0.75rem 0', borderBottom: '1px solid #eee' }}>
              📦 Réapprovisionnement de Laptop Dell XPS 13
            </li>
            <li style={{ padding: '0.75rem 0', borderBottom: '1px solid #eee' }}>
              💰 Facture #INV-2025-09-001 payée
            </li>
            <li style={{ padding: '0.75rem 0' }}>
              👤 Nouveau client : Digital Innovations
            </li>
          </ul>
        </div>
      </div>
    </div>
  )
}

export default Dashboard
