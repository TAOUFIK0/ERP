import React from 'react'

const Products: React.FC = () => {
  return (
    <div style={{ padding: '2rem' }}>
      <div style={{ 
        display: 'flex', 
        justifyContent: 'space-between', 
        alignItems: 'center',
        marginBottom: '2rem'
      }}>
        <h1>Gestion des Produits</h1>
        <button style={{
          padding: '0.75rem 1.5rem',
          backgroundColor: '#1976d2',
          color: 'white',
          border: 'none',
          borderRadius: '4px',
          cursor: 'pointer'
        }}>
          + Nouveau Produit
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
              <th style={{ padding: '1rem', textAlign: 'left', borderBottom: '1px solid #ddd' }}>SKU</th>
              <th style={{ padding: '1rem', textAlign: 'left', borderBottom: '1px solid #ddd' }}>Nom</th>
              <th style={{ padding: '1rem', textAlign: 'left', borderBottom: '1px solid #ddd' }}>Catégorie</th>
              <th style={{ padding: '1rem', textAlign: 'left', borderBottom: '1px solid #ddd' }}>Prix</th>
              <th style={{ padding: '1rem', textAlign: 'left', borderBottom: '1px solid #ddd' }}>Stock</th>
              <th style={{ padding: '1rem', textAlign: 'left', borderBottom: '1px solid #ddd' }}>Actions</th>
            </tr>
          </thead>
          <tbody>
            <tr>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>DELL-XPS13</td>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>Laptop Dell XPS 13</td>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>Informatique</td>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>€1,299.99</td>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>15</td>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>
                <button style={{ marginRight: '0.5rem', padding: '0.25rem 0.5rem' }}>Modifier</button>
                <button style={{ padding: '0.25rem 0.5rem', backgroundColor: '#dc004e', color: 'white', border: 'none' }}>Supprimer</button>
              </td>
            </tr>
            <tr>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>LOG-MX3</td>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>Souris Logitech MX Master 3</td>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>Accessoires</td>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>€99.99</td>
              <td style={{ padding: '1rem', borderBottom: '1px solid #eee' }}>50</td>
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

export default Products
