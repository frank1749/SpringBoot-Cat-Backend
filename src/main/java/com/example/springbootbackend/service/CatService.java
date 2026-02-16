package com.example.springbootbackend.service;

import com.example.springbootbackend.dto.BreedPublicDto;
import com.example.springbootbackend.dto.ImageResponseDto;

import java.util.List;

public interface CatService {
    List<BreedPublicDto> getAllBreeds();
    BreedPublicDto getBreedById(String breedId);
    List<BreedPublicDto> searchBreedsByName(String name);
    List<ImageResponseDto> getImagesByBreedId(String breedId);
}
