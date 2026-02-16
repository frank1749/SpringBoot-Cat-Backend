package com.example.springbootbackend.controller;

import com.example.springbootbackend.dto.BreedPublicDto;
import com.example.springbootbackend.dto.ImageResponseDto;
import com.example.springbootbackend.service.CatService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class CatController {

    private final CatService catService;

    @GetMapping("/breeds")
    public ResponseEntity<List<BreedPublicDto>> getAllBreeds() {
        List<BreedPublicDto> breeds = catService.getAllBreeds();
        return ResponseEntity.ok(breeds);
    }

    @GetMapping("/breeds/{breed_id}")
    public ResponseEntity<BreedPublicDto> getBreedById(@PathVariable("breed_id") String breedId) {
        BreedPublicDto breed = catService.getBreedById(breedId);
        return ResponseEntity.ok(breed);
    }

    @GetMapping("/breeds/search")
    public ResponseEntity<List<BreedPublicDto>> searchBreeds(@RequestParam String name) {
        List<BreedPublicDto> breeds = catService.searchBreedsByName(name);
        return ResponseEntity.ok(breeds);
    }

    @GetMapping("/images/search")
    public ResponseEntity<List<ImageResponseDto>> getImagesByBreedId(
            @RequestParam(value = "breed_ids", required = false) String breedIds,
            @RequestParam(value = "breed_id", required = false) String breedId
    ) {
        // Preferir `breed_ids` si se proporcionó (incluso si está vacío); usar `breed_id` solo si no se pasó `breed_ids`.
        String idToUse = (breedIds != null) ? breedIds : breedId;
        List<ImageResponseDto> images = catService.getImagesByBreedId(idToUse);
        return ResponseEntity.ok(images);
    }
}
