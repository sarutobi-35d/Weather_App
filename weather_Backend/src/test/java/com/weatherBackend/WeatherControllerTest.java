package com.weatherBackend;

import com.weatherBackend.EXTERNAL_API.DTOs.CityResponseDTO;
import com.weatherBackend.EXTERNAL_API.DTOs.CurrentWeatherResponseDTO;
import com.weatherBackend.EXTERNAL_API.DTOs.ForecastResponseDTO;
import com.weatherBackend.EXTERNAL_API.controller.WeatherController;
import com.weatherBackend.EXTERNAL_API.service.WeatherService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(WeatherController.class)
class WeatherControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private WeatherService weatherService;

    //TEST DE RECHERCHE DE LA MÉTÉO
    @Test
    void shouldSearchCitiesSuccessfully() throws Exception {

        // Arrange : préparer les données fictives
        CityResponseDTO paris = new CityResponseDTO();

        paris.setId(803267L);
        paris.setName("Paris");
        paris.setRegion("Île-de-France");
        paris.setCountry("France");
        paris.setLatitude(48.8566);
        paris.setLongitude(2.3522);

        CityResponseDTO douala = new CityResponseDTO();

        douala.setId(123456L);
        douala.setName("Douala");
        douala.setRegion("Littoral");
        douala.setCountry("Cameroon");
        douala.setLatitude(4.0511);
        douala.setLongitude(9.7679);

        when(weatherService.searchCities("Paris"))
                .thenReturn(List.of(paris, douala));

        // Act : effectuer une requête HTTP simulée
        mockMvc.perform(get("/api/weather/search")
                        .param("query", "Paris"))

                // Assert : vérifier la réponse HTTP
                .andExpect(status().isOk())

                // Vérifier le contenu JSON
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Paris"))
                .andExpect(jsonPath("$[0].country").value("France"))
                .andExpect(jsonPath("$[1].name").value("Douala"))
                .andExpect(jsonPath("$[1].country").value("Cameroon"));

        // Vérifier que le service a bien été appelé
        verify(weatherService).searchCities("Paris");
    }


    //TEST DE RÉCUPERATION DE LA MÉTÉO ACTUELLE
    @Test
    void shouldGetCurrentWeatherSuccessfully() throws Exception {

        // Arrange : préparer les données fictives
        CurrentWeatherResponseDTO weather = new CurrentWeatherResponseDTO();

        weather.setCityName("Paris");
        weather.setCountry("France");
        weather.setTemperatureC(18.5);
        weather.setFeelslikeC(17.2);
        weather.setHumidity(65);
        weather.setWindKph(12.5);
        weather.setWindDirection("NW");
        weather.setConditionText("Partly cloudy");
        weather.setConditionIcon("//cdn.weatherapi.com/icon.png");

        when(weatherService.getCurrentWeather(803267L))
                .thenReturn(weather);

        // Act : effectuer la requête HTTP
        mockMvc.perform(get("/api/weather/current")
                        .param("cityId", "803267"))

                // Assert : vérifier la réponse
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.cityName").value("Paris"))
                .andExpect(jsonPath("$.country").value("France"))
                .andExpect(jsonPath("$.temperatureC").value(18.5))
                .andExpect(jsonPath("$.feelslikeC").value(17.2))
                .andExpect(jsonPath("$.humidity").value(65))
                .andExpect(jsonPath("$.windKph").value(12.5))
                .andExpect(jsonPath("$.windDirection").value("NW"))
                .andExpect(jsonPath("$.conditionText").value("Partly cloudy"));

        verify(weatherService).getCurrentWeather(803267L);
    }

    // TEST DE RÉCUPÉRATION DES PRÉVISIONS MÉTÉOROLOGIQUES
    @Test
    void shouldGetForecastSuccessfully() throws Exception {

        // Arrange : préparer les données fictives
        ForecastResponseDTO day1 = new ForecastResponseDTO();

        day1.setDate("2026-11-29");
        day1.setMaxTempC(22.5);
        day1.setMinTempC(15.0);
        day1.setAvgTempC(18.5);
        day1.setMaxWindKph(15.0);
        day1.setAvgHumidity(65.0);
        day1.setDailyChangeOfRain(20);
        day1.setConditionText("Partly cloudy");
        day1.setConditionIcon("//cdn.weatherapi.com/icon.png");

        ForecastResponseDTO day2 = new ForecastResponseDTO();

        day2.setDate("2026-11-30");
        day2.setMaxTempC(24.0);
        day2.setMinTempC(16.0);
        day2.setAvgTempC(20.0);
        day2.setMaxWindKph(18.0);
        day2.setAvgHumidity(70.0);
        day2.setDailyChangeOfRain(40);
        day2.setConditionText("Sunny");
        day2.setConditionIcon("//cdn.weatherapi.com/icon.png");

        List<ForecastResponseDTO> forecast = List.of(day1, day2);

        when(weatherService.getForecast(803267L, 3))
                .thenReturn(forecast);

        // Act : effectuer la requête HTTP
        mockMvc.perform(get("/api/weather/forecast")
                        .param("cityId", "803267")
                        .param("days", "3"))

                // Assert : vérifier la réponse
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))

                .andExpect(jsonPath("$[0].date").value("2026-11-29"))
                .andExpect(jsonPath("$[0].maxTempC").value(22.5))
                .andExpect(jsonPath("$[0].minTempC").value(15.0))
                .andExpect(jsonPath("$[0].conditionText").value("Partly cloudy"))

                .andExpect(jsonPath("$[1].date").value("2026-11-30"))
                .andExpect(jsonPath("$[1].maxTempC").value(24.0))
                .andExpect(jsonPath("$[1].conditionText").value("Sunny"));

        verify(weatherService).getForecast(803267L, 3);
    }


    //                                                              //
    /* TESTS SUR LES CAS D'ERREUR... LES ERREURS HTTP DU CONTROLLER */
    //  //  //  //  //  //  //  //  //  //                          //

    //CAS D'ERREUR SUR LA RECHERCHE
    @Test
    void shouldReturnBadRequestWhenQueryIsMissing() throws Exception {

        // Act : envoyer une requête sans le paramètre query
        mockMvc.perform(get("/api/weather/search"))

                // Assert : vérifier la réponse HTTP
                .andExpect(status().isBadRequest());

        // Vérifier que le service n'a pas été appelé (d'ou verifyNoInteractions() à la place de verify()
        verifyNoInteractions(weatherService);
    }

    //CAS D'ERREUR SUR LA CONSULTATION
    @Test
    void shouldReturnBadRequestWhenCityIdIsInvalid() throws Exception {

        // Act : envoyer un cityId qui n'est pas numérique
        mockMvc.perform(get("/api/weather/current")
                        .param("cityId", "abc"))

                // Assert : vérifier la réponse HTTP
                .andExpect(status().isBadRequest());

        // Vérifier que le service n'a pas été appelé
        verifyNoInteractions(weatherService);
    }

    //CAS D'ERREUR SUR LES PRÉVISIONS
    @Test
    void shouldReturnBadRequestWhenDaysIsMissing() throws Exception {

        // Act : envoyer une requête sans le paramètre days
        mockMvc.perform(get("/api/weather/forecast")
                        .param("cityId", "803267"))

                // Assert : vérifier la réponse HTTP
                .andExpect(status().isBadRequest());

        // Vérifier que le service n'a pas été appelé
        verifyNoInteractions(weatherService);
    }

}
