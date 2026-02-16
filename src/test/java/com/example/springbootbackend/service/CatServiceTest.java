package com.example.springbootbackend.service;

import com.example.springbootbackend.client.TheCatApiClient;
import com.example.springbootbackend.dto.BreedPublicDto;
import com.example.springbootbackend.dto.ImageResponseDto;
import com.example.springbootbackend.service.impl.CatServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@DisplayName("CatService Tests")
class CatServiceTest {

    private CatService catService;

    @Mock
    private TheCatApiClient catApiClient;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        catService = new CatServiceImpl(catApiClient);
    }

    @Test
    @DisplayName("Get all breeds - exitoso")
    void testGetAllBreeds() {
        // Arrange
        BreedPublicDto b1 = BreedPublicDto.builder()
                .id("abys")
                .name("Abyssinian")
                .description("The Abyssinian...")
                .origin("Egypt")
                .build();

        BreedPublicDto b2 = BreedPublicDto.builder()
                .id("aege")
                .name("Aegean")
                .description("Native to the Greek islands...")
                .origin("Greece")
                .build();

        when(catApiClient.getAllBreedsPublic()).thenReturn(Arrays.asList(b1, b2));

        // Act
        List<?> result = catService.getAllBreeds();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(catApiClient, times(1)).getAllBreedsPublic();
    }

    @Test
    @DisplayName("Get breed by id - exitoso")
    void testGetBreedById() {
        // Arrange
        String breedId = "abys";
        BreedPublicDto mockResponse = BreedPublicDto.builder()
                .id(breedId)
                .name("Abyssinian")
                .origin("Egypt")
                .description("The Abyssinian is easy to care for...")
                .build();

        // 2. IMPORTANTE: Verifica que catApiClient sea el Mock inyectado arriba
        when(catApiClient.getBreedByIdPublic(breedId)).thenReturn(mockResponse);

        // Act
        // Aquí llamas a tu SERVICE, asegúrate de que el Service internamente
        // esté llamando a catApiClient.getBreedByIdPublic(breedId)
        BreedPublicDto result = catService.getBreedById(breedId);

        // Assert
        assertNotNull(result, "El resultado no debería ser nulo");
        assertEquals("Abyssinian", result.getName());
        assertEquals("Egypt", result.getOrigin());

        // Verificamos que el mock fue llamado exactamente una vez
        verify(catApiClient, times(1)).getBreedByIdPublic(breedId);
    }

    @Test
    @DisplayName("Get breed by id - breed ID vacío")
    void testGetBreedByIdEmpty() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> catService.getBreedById(""));

        verify(catApiClient, never()).getBreedByIdPublic(anyString());
    }

    @Test
    @DisplayName("Search breeds by name - exitoso")
    void testSearchBreedsByName() {
        // Arrange
        BreedPublicDto b1 = BreedPublicDto.builder().id("abys").name("Abyssinian").build();
        List<BreedPublicDto> mockBreeds = Collections.singletonList(b1);

        // Corregido: nombre del método en el client
        when(catApiClient.searchBreedsByNamePublic("Abyssinian")).thenReturn(mockBreeds);

        List<BreedPublicDto> result = catService.searchBreedsByName("Abyssinian");

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Abyssinian", result.get(0).getName());
        verify(catApiClient, times(1)).searchBreedsByNamePublic("Abyssinian");
    }

    @Test
    @DisplayName("Search breeds by name - nombre vacío")
    void testSearchBreedsByNameEmpty() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> catService.searchBreedsByName(""));

        verify(catApiClient, never()).searchBreedsByNamePublic(anyString());
    }

    @Test
    @DisplayName("Get images by breed id - exitoso")
    void testGetImagesByBreedId() {
        // Arrange
        ImageResponseDto image1 = new ImageResponseDto("img1", "https://example.com/img1.jpg", 1200, 800);
        ImageResponseDto image2 = new ImageResponseDto("img2", "https://example.com/img2.jpg", 1200, 800);
        List<ImageResponseDto> mockImages = Arrays.asList(image1, image2);

        when(catApiClient.getImagesByBreedId("1")).thenReturn(mockImages);

        // Act
        List<ImageResponseDto> result = catService.getImagesByBreedId("1");

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(catApiClient, times(1)).getImagesByBreedId("1");
    }

    @Test
    @DisplayName("Get images by breed id - breed ID vacío")
    void testGetImagesByBreedIdEmpty() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> catService.getImagesByBreedId(""));

        verify(catApiClient, never()).getImagesByBreedId(anyString());
    }
}
