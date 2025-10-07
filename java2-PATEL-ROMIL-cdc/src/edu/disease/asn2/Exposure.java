package edu.disease.asn2;
import java.util.Objects;
import java.util.UUID;

import java.time.LocalDateTime;

public class Exposure {
    UUID patientID;
    LocalDateTime dateTime;
    String exposureType;
    
    public Exposure(UUID patientID) {
		// TODO Auto-generated constructor stub
    	this.patientID=patientID;
	}
    
    public UUID getPatientID() {
		return patientID;
	}
    
    
    public void setDateTime(LocalDateTime dateTime) {
		this.dateTime = dateTime;
	}
    public LocalDateTime getDateTime() {
		return dateTime;
	}
    
    
    public String getExposureType() {
		return exposureType;
	}
    public void setExposureType(String exposureType) {
        if (!"D".equals(exposureType) && !"I".equals(exposureType)) {
        	
            throw new IllegalArgumentException(
                "Invalid exposure type: " + exposureType + ". Allowed values are 'D' or 'I'."
            );
        }
        this.exposureType = exposureType;
    }
    
    
    //By default, Object.equals() only checks memory reference (==).
    //equals(Object o) method is meant to check whether two objects are logically "equal", not just whether they’re the same memory reference.
    //But in real-world classes, like Exposure, we want two different objects (with same data) to be considered equal.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true; //same object reference 
        //If the other object is null, they cannot be equal → return false., OR  If the other object is not the same class (Exposure) → return false. we can use instanceOf (give true also on subclass is compared) , but getClass is stricter.
        if (o == null || getClass() != o.getClass()) return false;
        
        //at this point o is not null and its type is Exposure.
        Exposure exposure = (Exposure) o;
        
        
        // final check  already check , if obj is null, obj==o, obj class is same, then coma
        //Two Exposure objects are equal if they have the same patientID AND the same dateTime.
        return Objects.equals(patientID, exposure.patientID) &&
               Objects.equals(dateTime, exposure.dateTime);
    }
    
    
    //If two objects are equal according to equals, then they must return the same hashCode.Otherwise, collections like HashMap, HashSet, and HashTable break.
    //Hash-based collections use hashCode() to decide the "bucket" where an object is stored.
    //if two object with same values , then equal will give true , but has code will give other, so it should be overriden with a 'hascode'  method where we use all the parameter which is used in equals to generate same  hash code for two object having same values  .
    // WHY eg.   e1 and e2 have same values , so equal should return true , hashcode is NOT overidden   so , CODE : HashSet<Exposure> set = new HashSet<>(); ->  set.add(e1); -> set.add(e2);  compare e1 and e2 with equals (true) , and hashcode (false)  so it store them in HashSet , so even though both are same , stored twice , size =2,/
    
    // in code here equals comapre patientID, dateTime  so hashcode will do teh same;
    @Override
    public int hashCode() {
        return Objects.hash(patientID, dateTime);
    }
    @Override
   public  String toString() {
    	return " PatientID is : "+patientID+ " dateTime is : "+ dateTime+ "ExposureType is : "+exposureType;
    			
    }

}
