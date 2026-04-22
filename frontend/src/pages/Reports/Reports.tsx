import React from 'react'

const Reports: React.FC = () => {
  return (
    <div style={{ padding: '2rem' }}>
      <h1 style={{ marginBottom: '2rem' }}>Rapports et Statistiques</h1>
      
      {/* KPI Cards */}
      <div style={{ 
        display: 'grid', 
        gridTemplateColumns: 'repeat(auto-fit, minmax(250px, 1fr))', 
        gap: '1.5rem',
        marginBottom: '3rem'
      }}>
        <div style={{
          backgroundColor: 'white',
          padding: '1.5rem',
          borderRadius: '8px',
          boxShadow: '0 2px 4px rgba(0,0,0,0.1)',
          textAlign: 'center'
        }}>
          <h3 style={{ color: '#1976d2', margin: '0 0 0.5rem 0' }}>Chiffre d'Affaires</h3>
          <p style={{ fontSize: '2rem', fontWeight: 'bold', margin: '0', color: '#333' }}>€12,450</p>
          <p style={{ color: '#666', margin: '0.5rem 0 0 0' }}>Ce mois</p>
        </div>
        
        <div style={{
          backgroundColor: 'white',
          padding: '1.5rem',
          borderRadius: '8px',
          boxShadow: '0 2px 4px rgba(0,0,0,0.1)',
          textAlign: 'center'
        }}>
          <h3 style={{ color: '#4caf50', margin: '0 0 0.5rem 0' }}>Produits en Stock</h3>
          <p style={{ fontSize: '2rem', fontWeight: 'bold', margin: '0', color: '#333' }}>156</p>
          <p style={{ color: '#666', margin: '0.5rem 0 0 0' }}>Articles</p>
        </div>
        
        <div style={{
          backgroundColor: 'white',
          padding: '1.5rem',
          borderRadius: '8px',
          boxShadow: '0 2px 4px rgba(0,0,0,0.1)',
          textAlign: 'center'
        }}>
          <h3 style={{ color: '#ff9800', margin: '0 0 0.5rem 0' }}>Factures en Attente</h3>
          <p style={{ fontSize: '2rem', fontWeight: 'bold', margin: '0', color: '#333' }}>8</p>
          <p style={{ color: '#666', margin: '0.5rem 0 0 0' }}>À traiter</p>
        </div>
        
        <div style={{
          backgroundColor: 'white',
          padding: '1.5rem',
          borderRadius: '8px',
          boxShadow: '0 2px 4px rgba(0,0,0,0.1)',
          textAlign: 'center'
        }}>
          <h3 style={{ color: '#9c27b0', margin: '0 0 0.5rem 0' }}>Nouveaux Clients</h3>
          <p style={{ fontSize: '2rem', fontWeight: 'bold', margin: '0', color: '#333' }}>3</p>
          <p style={{ color: '#666', margin: '0.5rem 0 0 0' }}>Cette semaine</p>
        </div>
      </div>
      
      {/* Charts Placeholders */}
      <div style={{ display: 'grid', gridTemplateColumns: '1fr 1fr', gap: '2rem' }}>
        <div style={{
          backgroundColor: 'white',
          padding: '1.5rem',
          borderRadius: '8px',
          boxShadow: '0 2px 4px rgba(0,0,0,0.1)'
        }}>
          <h3 style={{ margin: '0 0 1rem 0' }}>Évolution des Ventes</h3>
          <div style={{
            height: '200px',
            backgroundColor: '#f5f5f5',
            display: 'flex',
            alignItems: 'center',
            justifyContent: 'center',
            borderRadius: '4px'
          }}>
            <p style={{ color: '#666' }}>Graphique des ventes (Chart.js à intégrer)</p>
          </div>
        </div>
        
        <div style={{
          backgroundColor: 'white',
          padding: '1.5rem',
          borderRadius: '8px',
          boxShadow: '0 2px 4px rgba(0,0,0,0.1)'
        }}>
          <h3 style={{ margin: '0 0 1rem 0' }}>Répartition par Catégorie</h3>
          <div style={{
            height: '200px',
            backgroundColor: '#f5f5f5',
            display: 'flex',
            alignItems: 'center',
            justifyContent: 'center',
            borderRadius: '4px'
          }}>
            <p style={{ color: '#666' }}>Graphique en secteurs (Chart.js à intégrer)</p>
          </div>
        </div>
      </div>
      
      {/* Quick Actions */}
      <div style={{ marginTop: '3rem' }}>
        <h3>Actions Rapides</h3>
        <div style={{ display: 'flex', gap: '1rem', marginTop: '1rem' }}>
          <button style={{
            padding: '0.75rem 1.5rem',
            backgroundColor: '#1976d2',
            color: 'white',
            border: 'none',
            borderRadius: '4px',
            cursor: 'pointer'
          }}>
            Exporter Rapport PDF
          </button>
          <button style={{
            padding: '0.75rem 1.5rem',
            backgroundColor: '#4caf50',
            color: 'white',
            border: 'none',
            borderRadius: '4px',
            cursor: 'pointer'
          }}>
            Exporter Données Excel
          </button>
          <button style={{
            padding: '0.75rem 1.5rem',
            backgroundColor: '#ff9800',
            color: 'white',
            border: 'none',
            borderRadius: '4px',
            cursor: 'pointer'
          }}>
            Planifier Rapport
          </button>
        </div>
      </div>
    </div>
  )
}

export default Reports
