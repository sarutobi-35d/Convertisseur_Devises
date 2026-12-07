
import { useEffect, useState } from 'react'
import './App.css'
import { getCurrencies, convertCurrency } from './services/currencyService';

function App() {

  const [currencies, setCurrencies] = useState([]);

  const [loading, setLoading] = useState(true);

  const [error, setError] = useState(null);

  const [amount, setAmount] = useState("");
  const [baseCurrency, setBaseCurrency] = useState("EUR");
  const [targetCurrency, setTargetCurrency] = useState("USD");

  const [conversionResult, setConversionResult] = useState(null);

  const [conversionError, setConversionError] = useState(null);
  const [isConverting, setIsConverting] = useState(false); //Savoir si une conversion est en cours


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

  async function handleConvert(event) {

    event.preventDefault();

    setConversionError(null);
    setConversionResult(null);
    setIsConverting(true);

    try {
      
      const conversionRequest = {
        amount: amount, 
        baseCurrency: baseCurrency,
        targetCurrency: targetCurrency
      };

      const result = await convertCurrency(conversionRequest);
      setConversionResult(result);

    } catch (error) {
      setConversionError(error.message);
    } finally{
      setIsConverting(false);
    }
    
  }
  

  return (
    <main>
        <h1>Convertisseur de devises</h1>

          <form onSubmit={handleConvert}>
              <div>
                  <label htmlFor="amount">Montant :</label>
                  <input
                      id="amount"
                      type="number"
                      min="0"
                      step="any"
                      value={amount}
                      onChange={(event) => setAmount(event.target.value)}
                      placeholder="Saisir un montant"
                  />
              </div>

              <div>
                  <label htmlFor="baseCurrency">Devise de départ :</label>
                  <select
                      id="baseCurrency"
                      value={baseCurrency}
                      onChange={(event) => setBaseCurrency(event.target.value)}
                  >
                      {currencies.map((currency) => (
                          <option
                              key={currency.iso_code}
                              value={currency.iso_code}
                          >
                              {currency.iso_code} - {currency.name}
                          </option>
                      ))}
                  </select>
              </div>

              <div>
                  <label htmlFor="targetCurrency">Devise cible :</label>
                  <select
                      id="targetCurrency"
                      value={targetCurrency}
                      onChange={(event) => setTargetCurrency(event.target.value)}
                  >
                      {currencies.map((currency) => (
                          <option
                              key={currency.iso_code}
                              value={currency.iso_code}
                          >
                              {currency.iso_code} - {currency.name}
                          </option>
                      ))}
                  </select>
              </div>

              <button type="submit" disabled={isConverting}>
                  {isConverting ? "Conversion en cours..." : "Convertir"}  
              </button>

          </form>

          {conversionError && (
            <p style={{color: "red"}} >{conversionError}</p>
          )}

          {conversionResult && (
              <section>
                  <h2>Résultat de la conversion</h2>
                  <p>
                      {conversionResult.amount} {conversionResult.baseCurrency}
                      {" = "}
                      {conversionResult.convertedAmount} {conversionResult.targetCurrency}
                  </p>
              </section>
          )}
    </main>
  );


  // return (
    
  //   <main>
  //     <h1>Convertisseur de devises</h1>
  //     <h2>Liste des devises</h2>
  //     <ul>
  //       {currencies.map((currency) => (
  //         <li key={currency.isoCode}>
  //           {currency.isoCode} - {currency.name}
  //           ({currency.symbol})
  //         </li>
  //       ))}
  //     </ul>
  //   </main>
    
  // );
}

export default App;
