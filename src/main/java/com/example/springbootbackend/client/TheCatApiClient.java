package com.example.springbootbackend.client;

import com.example.springbootbackend.dto.BreedApiDto;
import com.example.springbootbackend.dto.BreedPublicDto;
import com.example.springbootbackend.dto.ImageResponseDto;
import com.example.springbootbackend.exception.TheCatApiException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import jakarta.annotation.PostConstruct;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Component
@RequiredArgsConstructor
public class TheCatApiClient {

    private static final String BASE_URL = "https://api.thecatapi.com/v1";
    private static final Logger log = LoggerFactory.getLogger(TheCatApiClient.class);

    @Value("${thecatapi.key:}")
    private String apiKey;

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper; // ahora inyectado

    @PostConstruct
    public void checkApiKey() {
        if (apiKey == null || apiKey.isBlank()) {
            log.warn("thecatapi.key no está configurada. Las llamadas a TheCatAPI fallarán sin API key.");
        }
    }

    private HttpHeaders createHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.set("x-api-key", apiKey);
        return headers;
    }

    // Return public DTOs matching TheCatAPI structure
    public List<BreedPublicDto> getAllBreedsPublic() {
        String body = null;
        try {
            String url = BASE_URL + "/breeds";
            HttpEntity<String> entity = new HttpEntity<>(createHeaders());
            ResponseEntity<String> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    entity,
                    String.class
            );

            body = response.getBody();
            if (body == null || body.isEmpty()) {
                return Collections.emptyList();
            }

            BreedPublicDto[] publicDtos = objectMapper.readValue(body, BreedPublicDto[].class);
            return Arrays.asList(publicDtos);
        } catch (Exception e) {
            // Log raw body (trimmed) for debugging, do not expose raw body to clients
            if (body != null) {
                int len = Math.min(body.length(), 2000);
                log.error("TheCatAPI /breeds response (truncated {}): {}", len, body.substring(0, len));
            }
            log.error("Error parsing /breeds response", e);
            throw new RuntimeException("Error fetching breeds from TheCatAPI: " + e.getMessage(), e);
        }
    }

    public BreedPublicDto getBreedByIdPublic(String breedId) {
        String body = null;
        try {
            String url = BASE_URL + "/breeds/" + URLEncoder.encode(breedId, StandardCharsets.UTF_8);
            HttpEntity<String> entity = new HttpEntity<>(createHeaders());
            ResponseEntity<String> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    entity,
                    String.class
            );

            body = response.getBody();
            if (body == null || body.isEmpty()) {
                throw new RuntimeException("Breed not found: " + breedId);
            }

            BreedPublicDto dto = objectMapper.readValue(body, BreedPublicDto.class);
            return dto;
        } catch (Exception e) {
            if (body != null) {
                int len = Math.min(body.length(), 2000);
                log.error("TheCatAPI /breeds/{id} response (truncated {}): {}", len, body.substring(0, len));
            }
            log.error("Error parsing /breeds/{id} response", e);
            throw new RuntimeException("Error fetching breed from TheCatAPI: " + e.getMessage(), e);
        }
    }

    public List<BreedPublicDto> searchBreedsByNamePublic(String name) {
        String body = null;
        try {
            String url = BASE_URL + "/breeds/search?q=" + URLEncoder.encode(name, StandardCharsets.UTF_8);
            HttpEntity<String> entity = new HttpEntity<>(createHeaders());
            ResponseEntity<String> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    entity,
                    String.class
            );

            body = response.getBody();
            if (body == null || body.isEmpty()) {
                return Collections.emptyList();
            }

            BreedPublicDto[] publicDtos = objectMapper.readValue(body, BreedPublicDto[].class);
            return Arrays.asList(publicDtos);
        } catch (Exception e) {
            if (body != null) {
                int len = Math.min(body.length(), 2000);
                log.error("TheCatAPI /breeds/search response (truncated {}): {}", len, body.substring(0, len));
            }
            log.error("Error parsing /breeds/search response", e);
            throw new RuntimeException("Error searching breeds from TheCatAPI: " + e.getMessage(), e);
        }
    }

    public List<ImageResponseDto> getImagesByBreedId(String breedId) {
        String body = null;
        try {
            String encoded = URLEncoder.encode(breedId, StandardCharsets.UTF_8);
            String url = BASE_URL + "/images/search?breed_ids=" + encoded;
            HttpEntity<String> entity = new HttpEntity<>(createHeaders());
            ResponseEntity<String> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    entity,
                    String.class
            );

            body = response.getBody();
            if (body == null || body.isEmpty()) {
                return Collections.emptyList();
            }

            ImageResponseDto[] images = objectMapper.readValue(body, ImageResponseDto[].class);
            return Arrays.asList(images);
        } catch (Exception e) {
            if (body != null) {
                int len = Math.min(body.length(), 2000);
                log.error("TheCatAPI /images/search response (truncated {}): {}", len, body.substring(0, len));
            }
            log.error("Error parsing /images/search response", e);
            throw new TheCatApiException("Error fetching images from TheCatAPI: " + e.getMessage(), e);
        }
    }
}
