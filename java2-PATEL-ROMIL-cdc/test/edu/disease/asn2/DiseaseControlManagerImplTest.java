package edu.disease.asn2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class DiseaseControlManagerImplTest {

    private DiseaseControlManagerImpl manager;

    @BeforeEach
    void setUp() {
        manager = new DiseaseControlManagerImpl(5, 5);
    }

    @Test
    void testConstructorInvalidSizes() {
        assertThrows(IllegalArgumentException.class, () -> new DiseaseControlManagerImpl(-1, 5));
        assertThrows(IllegalArgumentException.class, () -> new DiseaseControlManagerImpl(5, -1));
        assertThrows(IllegalArgumentException.class, () -> new DiseaseControlManagerImpl(0, 0));
    }

    @Test
    void testAddDiseaseAndGetDisease() {
        Disease d1 = manager.addDisease("Flu", true);
        Disease d2 = manager.addDisease("Diabetes", false);

        assertNotNull(d1);
        assertNotNull(d2);
        assertEquals("Flu", d1.getName());
        assertEquals("Diabetes", d2.getName());

        Disease fetched = manager.getDisease(d1.getDiseaseId());
        assertEquals(d1, fetched);

        // disease not found
        assertNull(manager.getDisease(UUID.randomUUID()));
    }

    @Test
    void testAddDiseaseBeyondLimit() {
        DiseaseControlManagerImpl smallManager = new DiseaseControlManagerImpl(1, 1);
        smallManager.addDisease("Flu", true);
        assertThrows(IllegalStateException.class,
                () -> smallManager.addDisease("Another", false));
    }

    @Test
    void testAddPatientAndGetPatient() {
        Patient p1 = manager.addPatient("Alice", "Smith", 2, 2);
        Patient p2 = manager.addPatient("Bob", "Jones", 2, 2);

        assertNotNull(p1);
        assertNotNull(p2);
        assertEquals("Alice", p1.getFirstName());
        assertEquals("Smith", p1.getLastName());

        Patient fetched = manager.getPatient(p1.getPatientId());
        assertEquals(p1, fetched);

        // patient not found
        assertNull(manager.getPatient(UUID.randomUUID()));
    }

    @Test
    void testAddPatientBeyondLimit() {
        DiseaseControlManagerImpl smallManager = new DiseaseControlManagerImpl(1, 1);
        smallManager.addPatient("Alice", "Smith", 1, 1);
        assertThrows(IllegalStateException.class,
                () -> smallManager.addPatient("Bob", "Jones", 1, 1));
    }

    @Test
    void testAddDiseaseToPatientSuccess() {
        Disease d = manager.addDisease("Flu", true);
        Patient p = manager.addPatient("Alice", "Smith", 2, 2);

        manager.addDiseaseToPatient(p.getPatientId(), d.getDiseaseId());

        assertEquals(d.getDiseaseId(), p.getDiseaseIds()[0]);
    }

    @Test
    void testAddDiseaseToPatientInvalidIds() {
        Disease d = manager.addDisease("Flu", true);
        Patient p = manager.addPatient("Alice", "Smith", 1, 1);

        // invalid patient
        assertThrows(IllegalArgumentException.class,
                () -> manager.addDiseaseToPatient(UUID.randomUUID(), d.getDiseaseId()));

        // invalid disease
        assertThrows(IllegalArgumentException.class,
                () -> manager.addDiseaseToPatient(p.getPatientId(), UUID.randomUUID()));
    }

    @Test
    void testAddExposureToPatientSuccess() {
        Patient p = manager.addPatient("Alice", "Smith", 1, 2);
        Exposure e = new Exposure(p.getPatientId());
        e.setExposureType("D");

        manager.addExposureToPatient(p.getPatientId(), e);

        assertEquals(e, p.getExposures()[0]);
    }

    @Test
    void testAddExposureToPatientInvalidPatient() {
        Exposure e = new Exposure(UUID.randomUUID());
        e.setExposureType("T");

        assertThrows(IllegalArgumentException.class,
                () -> manager.addExposureToPatient(UUID.randomUUID(), e));
    }
}
