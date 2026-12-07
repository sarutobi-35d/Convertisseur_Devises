const API_BASE_URL = "http://localhost:8080/api";

export async function getCurrencies() {

    const response = await fetch(`${API_BASE_URL}/currencies`);

    if(!response.ok){
        throw new Error("Impossible de récupérer la liste des devises.")
    }

    const currencies = await response.json();

    return currencies;
    
}

export async function convertCurrency(conversionRequest) {

    const response = await fetch(`${API_BASE_URL}/conversions`, {

        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(conversionRequest)
    
    });

    if(!response.ok){

        const errorData = await response.json();

        throw new Error(errorData.message || errorData.message?.json(", ") || 
        "Une erreur est survenue lors de la conversion.");
    }

    return await response.json();
    
}