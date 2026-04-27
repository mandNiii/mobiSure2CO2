package com.fiabilidev.domain.contracts.enums;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AssistanceTypeTest {

    @Test
    void testValues() {
        AssistanceType[] values = AssistanceType.values();
        assertNotNull(values);
        assertTrue(values.length > 0);
    }

    @Test
    void testValueOf() {
        AssistanceType assistanceType = AssistanceType.valueOf("EMERGENCY_CALL");
        assertEquals("Services d'urgence (eCall)", assistanceType.getDescription());
    }
}