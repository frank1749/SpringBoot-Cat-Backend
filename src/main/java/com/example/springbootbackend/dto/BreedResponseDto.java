package com.example.springbootbackend.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class BreedResponseDto {
    private String id;
    private String url;
    private Integer width;
    private Integer height;
    private Breed breeds;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Breed {
        private String id;
        private String name;
        private String description;
        private String temperament;
        private String life_span; // changed to String to match TheCatAPI
        private String origin;
        private String country_code;
        private Weight weight;

        @Data
        @NoArgsConstructor
        @AllArgsConstructor
        @JsonIgnoreProperties(ignoreUnknown = true)
        public static class Weight {
            private String imperial;
            private String metric;
        }
    }
}
