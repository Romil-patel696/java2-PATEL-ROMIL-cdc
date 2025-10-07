package edu.disease.asn1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

//import java.time.LocalDateTime;
import java.util.UUID;


//assertEquals(expected, actual) → values are equal
//assertNotEquals(expected, actual) → values are not equal
//assertTrue(condition) → condition must be true
//assertFalse(condition) → condition must be false
//assertNull(obj) → object must be null
//assertNotNull(obj) → object must not be null
//assertThrows(Exception.class, () -> { code }) → checks exception thrown
public class PatientTest {
	@Test
    void testConstructorAndGetterSetterPatient() {
        Patient patient=new Patient(1, 1);
        
        UUID uid=UUID.randomUUID();
        patient.setPatientId(uid);
        patient.setFirstName("aman");
        patient.setLastName("patel");
        
//        
      assertThrows(IllegalArgumentException.class, ()-> new Patient(-1, -1));
      assertThrows(IllegalArgumentException.class, ()-> new Patient(2, -1));
      assertThrows(IllegalArgumentException.class, ()-> new Patient(-1, 2));
             
        
        
        UUID uid1=UUID.randomUUID();
        patient.addDiseaseId(uid1);
        assertThrows(IndexOutOfBoundsException.class, ()->patient.addDiseaseId(UUID.randomUUID()));
        
        Exposure exp=new Exposure(uid);
        patient.addExposure(exp);
        assertThrows(IndexOutOfBoundsException.class, ()->patient.addExposure(new Exposure(UUID.randomUUID())));
        
        
        assertEquals(uid, patient.getPatientId());
        assertEquals("aman", patient.getFirstName());
        assertEquals("patel", patient.getLastName());
        assertEquals(uid1, patient.getDiseaseIds()[0]);
        assertEquals(exp, patient.getExposures()[0]);
        
    }

    @Test
    void testEqualsAndHashCodePatient() {
   
    	UUID uid=UUID.randomUUID();
    	// init everything done  
        Patient p1=new Patient(20, 20);
        p1.setPatientId(uid);
        p1.setFirstName("romil");
        p1.setLastName("patel");
        
        
        Patient p2=new Patient(20, 20);
        p2.setPatientId(uid);
        p2.setFirstName("romil");
        p2.setLastName("patel");
        
        
        Patient p3=new Patient(30, 30);
        p3.setPatientId(UUID.randomUUID());
        p3.setFirstName("navin");
        p3.setLastName("patel");
  

        //exp1 and exp2 have same values .. ==> all this will be true 
        assertTrue(p1.equals(p1));
        assertTrue(p1.equals(p2));
        assertTrue(p2.equals(p1));
        //has code will be equal 
        assertEquals(p1.hashCode(), p2.hashCode());
         
        //exp1 and exp3 are not equal ...
        
        assertFalse(p1.equals(p3));
        
        assertFalse(p1.equals(null));
        assertFalse(p1.equals("string"));
    }

    @Test
    void testToStringPatient() {
        UUID uid=UUID.randomUUID();
        Patient pZ=new Patient(40, 40);
        String strFN="Hello";
        String strLN="Hiii";
       pZ.setFirstName(strFN);
       pZ.setLastName(strLN);
       pZ.setPatientId(uid);
       
       

        String str=pZ.toString();
        assertTrue(str.contains(uid.toString()));
        assertTrue(str.contains(strFN));
        assertTrue(str.contains(strLN));
    }
    
 
    
}
