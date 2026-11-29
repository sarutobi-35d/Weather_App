package com.weatherBackend;

import com.weatherBackend.EXTERNAL_API.DTOs.WeatherApiCityDTO;
import com.weatherBackend.EXTERNAL_API.DTOs.WeatherApiCurrentDTO;
import com.weatherBackend.EXTERNAL_API.DTOs.WeatherApiForecastDTO;
import com.weatherBackend.EXTERNAL_API.client.WeatherApiClient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

@SpringBootTest
public class WeatherApiClientTest {

    //TEST D'INTÉGRATION SUR LE CLIENT... COMMUNICATION AVEC WeatherAPI

        @Autowired
        private WeatherApiClient weatherApiClient;

        @Test
        void shouldSearchCities() {

            List<WeatherApiCityDTO> cities =
                    weatherApiClient.searchCities("Paris");

            assertNotNull(cities);
            assertFalse(cities.isEmpty());

            cities.forEach(city ->
                    System.out.println(city.getName() + " - " + city.getCountry())
            );
        }

    @Test
    void shouldGetForecastSuccessfully() {

        // Identifiant WeatherAPI de Paris
        Long cityId = 803267L;

        // Nombre de jours souhaité
        int days = 3;

        WeatherApiForecastDTO forecast =
                weatherApiClient.getForecast(cityId, days);

        assertNotNull(forecast);
        assertNotNull(forecast.getForecast());
        assertNotNull(forecast.getForecast().getForecastday());

        assertFalse(forecast.getForecast().getForecastday().isEmpty());
        assertEquals(3, forecast.getForecast().getForecastday().size());

        forecast.getForecast().getForecastday().forEach(day -> {
            System.out.println("Date : " + day.getDate());
            System.out.println("Température maximale : " + day.getDay().getMaxTempC());
            System.out.println("Température minimale : " + day.getDay().getMinTempC());
            System.out.println("----------------------------");
        });
    }

    @Test
    void shouldGetCurrentWeatherSuccessfully() {

        // Appel réel à WeatherAPI
        WeatherApiCurrentDTO response =
                weatherApiClient.getCurrentWeather(803267L);

        // Vérification de la réponse
        assertNotNull(response);
        assertNotNull(response.getLocationDTO());
        assertNotNull(response.getCurrentDataDTO());

        // Vérification de la localisation
        assertEquals("Paris", response.getLocationDTO().getName());
        assertEquals("France", response.getLocationDTO().getCountry());

        // Vérification des données météo
        assertNotNull(response.getCurrentDataDTO().getTempC());
        assertNotNull(response.getCurrentDataDTO().getHumidity());
        assertNotNull(response.getCurrentDataDTO().getConditionDTO());
    }



}
