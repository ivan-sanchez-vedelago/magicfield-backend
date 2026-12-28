package com.magicfield.backend.service;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ScryfallServiceTest {

    @Test
    void canonicalizesColorIdentityInWubrgOrder() {
        assertEquals("WUG", ScryfallService.extractColorIdentity(
                Map.of("color_identity", List.of("G", "U", "W"))));
    }

    @Test
    void keepsColorlessIdentityDistinctFromMissingIdentity() {
        assertEquals("", ScryfallService.extractColorIdentity(
                Map.of("color_identity", List.of())));
        assertNull(ScryfallService.extractColorIdentity(Map.of()));
    }
}
