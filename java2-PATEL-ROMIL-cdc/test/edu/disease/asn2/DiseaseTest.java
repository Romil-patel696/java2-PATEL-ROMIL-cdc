package edu.disease.asn2;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class DiseaseTest {

    @Test
    void testInfectiousDiseaseExamples() {
        Disease d = new InfectiousDisease();
        String[] examples = d.getExamples();
        assertEquals(4, examples.length);
        assertTrue(examples[0].equalsIgnoreCase("COVID-19"));
    }

    @Test
    void testNonInfectiousDiseaseExamples() {
        Disease d = new NonInfectiousDisease();
        String[] examples = d.getExamples();
        assertEquals(4, examples.length);
        assertTrue(examples[0].equalsIgnoreCase("Diabetes"));
    }

    @Test
    void testSettersAndGetters() {
        Disease d = new InfectiousDisease();
        UUID id = UUID.randomUUID();
        d.setDiseaseId(id);
        d.setName("TestDisease");

        assertEquals(id, d.getDiseaseId());
        assertEquals("TestDisease", d.getName());
    }

    @Test
    void testEqualsAndHashCode() {
        UUID id = UUID.randomUUID();

        Disease d1 = new InfectiousDisease();
        d1.setDiseaseId(id);
        d1.setName("Flu");

        Disease d2 = new NonInfectiousDisease();
        d2.setDiseaseId(id);
        d2.setName("SomeDisease");

        assertEquals(d1, d2);
        assertEquals(d1.hashCode(), d2.hashCode());
    }

    @Test
    void testNotEquals() {
        Disease d1 = new InfectiousDisease();
        d1.setDiseaseId(UUID.randomUUID());

        Disease d2 = new InfectiousDisease();
        d2.setDiseaseId(UUID.randomUUID());

        assertNotEquals(d1, d2);
    }

    @Test
    void testToString() {
        Disease d = new InfectiousDisease();
        d.setDiseaseId(UUID.randomUUID());
        d.setName("Flu");
        String s = d.toString();
        assertTrue(s.contains("Disease{"));
        assertTrue(s.contains("Flu"));
    }
}
