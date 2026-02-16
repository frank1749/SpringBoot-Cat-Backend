package com.example.springbootbackend.controller;

import com.example.springbootbackend.dto.BreedPublicDto;
import com.example.springbootbackend.dto.ImageResponseDto;
import com.example.springbootbackend.service.CatService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Collections;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CatController.class)
@DisplayName("CatController Tests")
class CatControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CatService catService;

    private BreedPublicDto createBreed(String id, String name, String origin) {
        BreedPublicDto b = new BreedPublicDto();
        b.setId(id);
        b.setName(name);
        b.setOrigin(origin);
        return b;
    }

    @Test
    @DisplayName("GET /api/breeds - exitoso")
    void testGetAllBreeds() throws Exception {
        BreedPublicDto b1 = createBreed("abys", "Abyssinian", "Egypt");
        BreedPublicDto b2 = createBreed("aege", "Aegean", "Greece");

        when(catService.getAllBreeds()).thenReturn(Arrays.asList(b1, b2));

        mockMvc.perform(get("/api/breeds"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Abyssinian"))
                .andExpect(jsonPath("$[1].name").value("Aegean"));

        verify(catService, times(1)).getAllBreeds();
    }

    @Test
    @DisplayName("GET /api/breeds/{breed_id} - exitoso")
    void testGetBreedById() throws Exception {
        BreedPublicDto b = createBreed("abys", "Abyssinian", "Egypt");
        when(catService.getBreedById("abys")).thenReturn(b);

        mockMvc.perform(get("/api/breeds/abys"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Abyssinian"))
                .andExpect(jsonPath("$.origin").value("Egypt"));

        verify(catService, times(1)).getBreedById("abys");
    }

    @Test
    @DisplayName("GET /api/breeds/search - exitoso")
    void testSearchBreeds() throws Exception {
        BreedPublicDto b = createBreed("abys", "Abyssinian", "Egypt");
        when(catService.searchBreedsByName("Abyssinian")).thenReturn(Collections.singletonList(b));

        mockMvc.perform(get("/api/breeds/search?name=Abyssinian"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Abyssinian"));

        verify(catService, times(1)).searchBreedsByName("Abyssinian");
    }

    @Test
    @DisplayName("GET /api/images/search - exitoso")
    void testGetImagesByBreedId() throws Exception {
        ImageResponseDto image1 = new ImageResponseDto("img1", "https://example.com/img1.jpg", 1200, 800);
        ImageResponseDto image2 = new ImageResponseDto("img2", "https://example.com/img2.jpg", 1200, 800);

        when(catService.getImagesByBreedId("abys")).thenReturn(Arrays.asList(image1, image2));

        mockMvc.perform(get("/api/images/search?breed_ids=abys"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].url").value("https://example.com/img1.jpg"))
                .andExpect(jsonPath("$[1].url").value("https://example.com/img2.jpg"));

        verify(catService, times(1)).getImagesByBreedId("abys");
    }

    @Test
    @DisplayName("GET /api/images/search - error cuando breed_id vacío")
    void testGetImagesByBreedIdEmpty() throws Exception {
        when(catService.getImagesByBreedId(""))
                .thenThrow(new IllegalArgumentException("Breed ID cannot be empty"));

        mockMvc.perform(get("/api/images/search?breed_ids="))
                .andExpect(status().isBadRequest());

        verify(catService, times(1)).getImagesByBreedId("");
    }
}
