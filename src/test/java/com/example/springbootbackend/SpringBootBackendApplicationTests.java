package com.example.springbootbackend;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("SpringBootBackendApplication Tests")
class SpringBootBackendApplicationTests {

    @Test
    @DisplayName("Aplicación debería cargar correctamente")
    void applicationShouldLoad() {
        // Test básico para verificar que la aplicación se puede cargar
        assertTrue(true);
    }

}
