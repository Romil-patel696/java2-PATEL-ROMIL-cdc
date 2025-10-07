package edu.disease.asn2;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.Test;

public class PatientTest {

    @Test
    void testConstructorAndGetterSetterPatient() {
        Patient patient = new Patient(1, 1);

        UUID uid = UUID.randomUUID();
        patient.setPatientId(uid);
        patient.setFirstName("aman");
        patient.setLastName("patel");
        assertThrows(IllegalArgumentException.class, () -> new Patient(-1, -1));
        assertThrows(IllegalArgumentException.class, () -> new Patient(2, -1));
        assertThrows(IllegalArgumentException.class, () -> new Patient(-1, 2));
        
        UUID uid1 = UUID.randomUUID();
        patient.addDiseaseId(uid1);
        assertThrows(IndexOutOfBoundsException.class, () -> patient.addDiseaseId(UUID.randomUUID()));


        Exposure exp = new Exposure(uid);
        patient.addExposure(exp);
        assertThrows(IndexOutOfBoundsException.class, () -> patient.addExposure(new Exposure(UUID.randomUUID())));

        // Getters
        assertEquals(uid, patient.getPatientId());
        assertEquals("aman", patient.getFirstName());
        assertEquals("patel", patient.getLastName());
        assertEquals(uid1, patient.getDiseaseIds()[0]);
        assertEquals(exp, patient.getExposures()[0]);
    }

    @Test
    void testEqualsAndHashCodePatient() {
        UUID uid = UUID.randomUUID();

        Patient p1 = new Patient(20, 20);
        p1.setPatientId(uid);
        p1.setFirstName("romil");
        p1.setLastName("patel");

        Patient p2 = new Patient(20, 20);
        p2.setPatientId(uid);
        p2.setFirstName("romil");
        p2.setLastName("patel");

        Patient p3 = new Patient(30, 30);
        p3.setPatientId(UUID.randomUUID());
        p3.setFirstName("navin");
        p3.setLastName("patel");

        assertTrue(p1.equals(p1));
        assertTrue(p1.equals(p2));
        assertEquals(p1.hashCode(), p2.hashCode());

        assertFalse(p1.equals(p3));
        assertFalse(p1.equals(null));
        assertFalse(p1.equals("string"));
    }

    @Test
    void testToStringPatient() {
        UUID uid = UUID.randomUUID();
        Patient pZ = new Patient(40, 40);
        String strFN = "Hello";
        String strLN = "Hiii";
        pZ.setFirstName(strFN);
        pZ.setLastName(strLN);
        pZ.setPatientId(uid);

        String str = pZ.toString();
        assertTrue(str.contains(uid.toString()));
        assertTrue(str.contains(strFN));
        assertTrue(str.contains(strLN));
    }

    @Test
    void testSortingPatients() {
        Patient p1 = new Patient(5, 5);
        p1.setFirstName("Alice");
        p1.setLastName("Smith");

        Patient p2 = new Patient(5, 5);
        p2.setFirstName("Bob");
        p2.setLastName("Anderson");

        Patient p3 = new Patient(5, 5);
        p3.setFirstName("Charlie");
        p3.setLastName("Smith");

        Patient p4 = new Patient(5, 5);
        p4.setFirstName("alex");
        p4.setLastName("smith"); //same lastName lowercase →case-insensitive check

        List<Patient> patients = Arrays.asList(p1, p2, p3, p4);
        patients.sort(null); 

        assertEquals("Anderson", patients.get(0).getLastName());
//        assertEquals("Smith", patients.get(1).getLastName());
        assertEquals("Smith", patients.get(2).getLastName());
        assertEquals("Smith", patients.get(3).getLastName());
        assertTrue(
        	    patients.get(1).getFirstName().equalsIgnoreCase("Alice")||
        	    patients.get(1).getFirstName().equalsIgnoreCase("alex")
        	);
        	assertTrue(
        	    patients.get(2).getFirstName().equalsIgnoreCase("Alice")||
        	    patients.get(2).getFirstName().equalsIgnoreCase("alex")
        	);

        assertEquals("Charlie", patients.get(3).getFirstName());
    }
}
