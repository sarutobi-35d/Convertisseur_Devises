
import { useEffect, useState } from 'react'
import './App.css'
import { getCurrencies } from './services/currencyService';

function App() {

  const [currencies, setCurrencies] = useState([]);

  const [loading, setLoading] = useState(true);

  const [error, setError] = useState(null);

  useEffect(() => {

    async function fetchCurrencies() {
      
      try{

        const data = await getCurrencies();
        
        setCurrencies(data);

      } catch (error){
         setError(error.message);
      } finally{
        setLoading(false);
      }

    }

    fetchCurrencies();

  }, []);

  if(loading){
    return <p>Chargement des devises...</p>;
  }

  if(error){
    return <p>Erreur: {error}</p>;  
  }

  return (
    
    <main>
      <h1>Convertisseur de devises</h1>
      <h2>Liste des devises</h2>
      <ul>
        {currencies.map((currency) => (
          <li key={currency.isoCode}>
            {currency.isoCode} - {currency.name}
            ({currency.symbol})
          </li>
        ))}
      </ul>
    </main>
    
  );
}

export default App;
