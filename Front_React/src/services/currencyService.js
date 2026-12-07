const API_BASE_URL = "http://localhost:8080/api";

export async function getCurrencies() {

    const response = await fetch(`${API_BASE_URL}/currencies`);

    if(!response.ok){
        throw new Error("Impossible de récupérer la liste des devises.")
    }

    const currencies = await response.json();

    return currencies;
    
}