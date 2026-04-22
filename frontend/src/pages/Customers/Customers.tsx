import React from 'react'

const Customers: React.FC = () => {
  return (
    <div style={{ padding: '2rem' }}>
      <div style={{ 
        display: 'flex', 
        justifyContent: 'space-between', 
        alignItems: 'center',
        marginBottom: '2rem'
      }}>
        <h1>Gestion des Clients</h1>
        <button style={{
          padding: '0.75rem 1.5rem',
          backgroundColor: '#1976d2',
          color: 'white',
          border: 'none',
          borderRadius: '4px',
          cursor: 'pointer'
        }}>
          + Nouveau Client
        </button>
      </div>
      
      <div style={{
        backgroundColor: 'white',
        borderRadius: '8px',
        boxShadow: '0 2px 4px rgba(0,0,0,0.1)',
        overflow: 'hidden'
      }}>
        <table style={{ width: '100%', borderCollapse: 'collapse' }}>
          <thead style={{ backgroundColor: '#f5f5f5' }}>
            <tr>
              <th style={{ padding: '1rem', textAlign: 'left', borderBottom: '1px solid #ddd' }}>Nom</th>
              <th style={{ padding: '1rem', textAlign: 'left', borderBottom: '1px solid #ddd' }}>Email</th>
              <th style={{ padding: '1rem', textAlign: 'left', borderBottom: '1px solid #ddd' }}>Téléphone</th>
              <th style={{ padding: '1rem', textAlign: 'left', borderBottom: '1px solid #ddd' }}>Adresse</th>
              <th style={{ padding: '1rem', textAlign: 'left', borderBottom: '1px solid #ddd' }}>Actions</th>
            </tr>
          </thead>
          <tbody>
            <tr>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>Acme Corporation</td>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>contact@acme.com</td>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>+33 1 23 45 67 89</td>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>123 Rue de la Paix, Paris</td>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>
                <button style={{ marginRight: '0.5rem', padding: '0.25rem 0.5rem' }}>Modifier</button>
                <button style={{ padding: '0.25rem 0.5rem', backgroundColor: '#dc004e', color: 'white', border: 'none' }}>Supprimer</button>
              </td>
            </tr>
            <tr>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>TechStart SAS</td>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>info@techstart.fr</td>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>+33 4 56 78 90 12</td>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>456 Avenue Innovation, Lyon</td>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>
                <button style={{ marginRight: '0.5rem', padding: '0.25rem 0.5rem' }}>Modifier</button>
                <button style={{ padding: '0.25rem 0.5rem', backgroundColor: '#dc004e', color: 'white', border: 'none' }}>Supprimer</button>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>
  )
}

export default Customers
