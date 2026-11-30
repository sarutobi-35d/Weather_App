import api from "./api";

//LISTE DES VILLES
export const searchCities = async (query) => {

    //response CONTIENT LA REPONSE RECUE DU BACKEND
    const response = await api.get("/api/weather/search", {

        params: {query}
    });

    return response.data; //CONTIENT LES DONNÉES JSON RENVOYÉES PAR SPRING BOOT
};

//RÉCUPÉRER LA MÉTÉO ACTUELLE
export const getCurrentWeather = async (cityId) => {

    const response = await api.get("/api/weather/current",
        {
            params: {cityId}
        });

        return response.data;
};

//RÉCUPÉRER LES PRÉVISIONS
export const getForecast = async (cityId, days) => {

    const response = await api.get("/api/weather/forecast",
        {
            params: {cityId, days}
        }
    );

    return response.data;
};