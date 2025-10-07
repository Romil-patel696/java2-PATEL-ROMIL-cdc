
package edu.disease.asn1;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import java.util.UUID;

import org.junit.jupiter.api.Test;

public class ExposureTest {
//	assertEquals(expected, actual) → values are equal
//	assertNotEquals(expected, actual) → values are not equal
//	assertTrue(condition) → condition must be true
//	assertFalse(condition) → condition must be false
//	assertNull(obj) → object must be null
//	assertNotNull(obj) → object must not be null
//	assertThrows(Exception.class, () -> { code }) → checks exception thrown
	@Test
    void testConstructorAndGetterSetter() {
        UUID uid=UUID.randomUUID();
        Exposure exp=new Exposure(uid);

        LocalDateTime dt=LocalDateTime.now();
        exp.setDateTime(dt);
        exp.setExposureType("D");

        assertEquals(uid, exp.getPatientID());
        assertEquals(dt, exp.getDateTime());
        assertEquals("D", exp.getExposureType());
    }
	
    @Test
    void testExposureType() {
        Exposure exp=new Exposure(UUID.randomUUID());
        assertThrows(IllegalArgumentException.class, () -> exp.setExposureType("X"));
    }

    @Test
    void testEqualsAndHashCode() {
        UUID uid=UUID.randomUUID();
        LocalDateTime dt=LocalDateTime.now();

        Exposure exp1=new Exposure(uid);
        exp1.setDateTime(dt);
        exp1.setExposureType("D");

        Exposure exp2=new Exposure(uid);
        exp2.setDateTime(dt);
        exp2.setExposureType("D");

        Exposure exp3=new Exposure(UUID.randomUUID());
        exp3.setDateTime(dt);

        //exp1 and exp2 have same values .. ==> all this will be true 
        assertTrue(exp1.equals(exp1));
        assertTrue(exp1.equals(exp2));
        assertTrue(exp2.equals(exp1));
        //has code will be equal 
        assertEquals(exp1.hashCode(), exp2.hashCode());
         
        //exp1 and exp3 are not equal ...
        assertFalse(exp1.equals(exp3));
        assertFalse(exp1.equals(null));
        assertFalse(exp1.equals("string"));
    }

    @Test
    void testToString() {
        UUID uid=UUID.randomUUID();
        LocalDateTime dt=LocalDateTime.now();
        Exposure exp=new Exposure(uid);
        exp.setDateTime(dt);
        exp.setExposureType("I");

        String str=exp.toString();
        assertTrue(str.contains(uid.toString()));
        assertTrue(str.contains(dt.toString()));
        assertTrue(str.contains("I"));
    }
}

