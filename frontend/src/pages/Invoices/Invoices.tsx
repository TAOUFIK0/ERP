import React from 'react'

const Invoices: React.FC = () => {
  return (
    <div style={{ padding: '2rem' }}>
      <div style={{ 
        display: 'flex', 
        justifyContent: 'space-between', 
        alignItems: 'center',
        marginBottom: '2rem'
      }}>
        <h1>Gestion des Factures</h1>
        <button style={{
          padding: '0.75rem 1.5rem',
          backgroundColor: '#1976d2',
          color: 'white',
          border: 'none',
          borderRadius: '4px',
          cursor: 'pointer'
        }}>
          + Nouvelle Facture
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
              <th style={{ padding: '1rem', textAlign: 'left', borderBottom: '1px solid #ddd' }}>Numéro</th>
              <th style={{ padding: '1rem', textAlign: 'left', borderBottom: '1px solid #ddd' }}>Client</th>
              <th style={{ padding: '1rem', textAlign: 'left', borderBottom: '1px solid #ddd' }}>Date</th>
              <th style={{ padding: '1rem', textAlign: 'left', borderBottom: '1px solid #ddd' }}>Montant Total</th>
              <th style={{ padding: '1rem', textAlign: 'left', borderBottom: '1px solid #ddd' }}>Statut</th>
              <th style={{ padding: '1rem', textAlign: 'left', borderBottom: '1px solid #ddd' }}>Actions</th>
            </tr>
          </thead>
          <tbody>
            <tr>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>INV-2024-001</td>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>Acme Corporation</td>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>15/01/2024</td>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>€1,399.98</td>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>
                <span style={{ 
                  padding: '0.25rem 0.5rem', 
                  backgroundColor: '#4caf50', 
                  color: 'white', 
                  borderRadius: '4px',
                  fontSize: '0.8rem'
                }}>
                  PAYÉE
                </span>
              </td>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>
                <button style={{ marginRight: '0.5rem', padding: '0.25rem 0.5rem' }}>Voir</button>
                <button style={{ marginRight: '0.5rem', padding: '0.25rem 0.5rem' }}>Modifier</button>
                <button style={{ padding: '0.25rem 0.5rem', backgroundColor: '#dc004e', color: 'white', border: 'none' }}>Supprimer</button>
              </td>
            </tr>
            <tr>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>INV-2024-002</td>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>TechStart SAS</td>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>18/01/2024</td>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>€199.98</td>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>
                <span style={{ 
                  padding: '0.25rem 0.5rem', 
                  backgroundColor: '#ff9800', 
                  color: 'white', 
                  borderRadius: '4px',
                  fontSize: '0.8rem'
                }}>
                  EN ATTENTE
                </span>
              </td>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>
                <button style={{ marginRight: '0.5rem', padding: '0.25rem 0.5rem' }}>Voir</button>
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

export default Invoices
