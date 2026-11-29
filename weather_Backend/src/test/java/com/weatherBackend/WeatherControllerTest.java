package com.weatherBackend;

import com.weatherBackend.EXTERNAL_API.DTOs.CityResponseDTO;
import com.weatherBackend.EXTERNAL_API.controller.WeatherController;
import com.weatherBackend.EXTERNAL_API.service.WeatherService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(WeatherController.class)
class WeatherControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private WeatherService weatherService;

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
}
