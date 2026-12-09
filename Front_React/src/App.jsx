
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
    <main className="app-container">
        <section className="converter-card">

            <header className="app-header">
                <div className="app-icon">⇄</div>
                <h1>Convertisseur de devises</h1>
                <p>
                    Convertissez vos devises simplement et consultez
                    les derniers taux de change disponibles.
                </p>
            </header>

            <form className="converter-form" onSubmit={handleConvert}>

                <div className="form-group">
                    <label htmlFor="amount">Montant à convertir</label>
                    <input
                        id="amount"
                        type="number"
                        min="0"
                        step="any"
                        value={amount}
                        onChange={(event) => setAmount(event.target.value)}
                        placeholder="Ex. : 100"
                    />
                </div>

                <div className="currency-fields">
                    <div className="form-group">
                        <label htmlFor="baseCurrency">De</label>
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

                    <div className="form-group">
                        <label htmlFor="targetCurrency">Vers</label>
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
                </div>

                <button
                    className="convert-button"
                    type="submit"
                    disabled={isConverting}
                >
                    {isConverting ? "Conversion en cours..." : "Convertir"}
                </button>

            </form>

            {conversionError && (
                <div className="error-message">
                    {conversionError}
                </div>
            )}

            {conversionResult && (
                <section className="result-card">
                    <p className="result-label">Résultat de la conversion</p>

                    <h2>
                        {conversionResult.convertedAmount}{" "}
                        {conversionResult.targetCurrency}
                    </h2>

                    <p className="result-description">
                        {conversionResult.amount} {conversionResult.baseCurrency}
                        {" = "}
                        {conversionResult.convertedAmount}{" "}
                        {conversionResult.targetCurrency}
                    </p>

                    <div className="result-details">
                        <p>
                            Taux de change :{" "}
                            <strong>{conversionResult.exchangeRate}</strong>
                        </p>
                        <p>
                            Date du taux :{" "}
                            <strong>{conversionResult.rateDate}</strong>
                        </p>
                    </div>
                </section>
            )}

            <footer className="app-footer">
                Taux de change fournis par Frankfurter
            </footer>

        </section>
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
