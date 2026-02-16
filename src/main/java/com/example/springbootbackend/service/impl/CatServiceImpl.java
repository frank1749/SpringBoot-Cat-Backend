package com.example.springbootbackend.service.impl;

import com.example.springbootbackend.client.TheCatApiClient;
import com.example.springbootbackend.dto.BreedPublicDto;
import com.example.springbootbackend.dto.ImageResponseDto;
import com.example.springbootbackend.service.CatService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service to manage inquiries about cat breeds and images.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class CatServiceImpl implements CatService {

    private final TheCatApiClient catApiClient;

    @Override
    public List<BreedPublicDto> getAllBreeds() {
        log.trace("Fetching all breeds from TheCatApiClient");
        List<BreedPublicDto> result = catApiClient.getAllBreedsPublic();
        log.trace("Fetched {} breeds", result == null ? 0 : result.size());
        return result;
    }

    @Override
    public BreedPublicDto getBreedById(String breedId) {
        if (breedId == null || breedId.isBlank()) {
            log.warn("getBreedById called with empty breedId");
            throw new IllegalArgumentException("Breed ID cannot be empty");
        }
        log.trace("Fetching breed by id {}", breedId);
        BreedPublicDto result = catApiClient.getBreedByIdPublic(breedId);
        log.trace("Fetched breed id {} => {}", breedId, result == null ? "<null>" : result.getName());
        return result;
    }

    @Override
    public List<BreedPublicDto> searchBreedsByName(String name) {
        if (name == null || name.isBlank()) {
            log.warn("searchBreedsByName called with empty name");
            throw new IllegalArgumentException("Search name cannot be empty");
        }
        log.trace("Searching breeds by name: {}", name);
        List<BreedPublicDto> result = catApiClient.searchBreedsByNamePublic(name);
        log.trace("Search returned {} items for name={}", result == null ? 0 : result.size(), name);
        return result;
    }

    @Override
    public List<ImageResponseDto> getImagesByBreedId(String breedId) {
        if (breedId == null || breedId.isBlank()) {
            log.warn("getImagesByBreedId called with empty breedId");
            throw new IllegalArgumentException("Breed ID cannot be empty");
        }
        log.trace("Fetching images for breed id {}", breedId);
        List<ImageResponseDto> result = catApiClient.getImagesByBreedId(breedId);
        log.trace("Fetched {} images for breed {}", result == null ? 0 : result.size(), breedId);
        return result;
    }
}
