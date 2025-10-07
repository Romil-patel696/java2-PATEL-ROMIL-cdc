package edu.disease.asn2;

import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;
public class Patient implements Comparable<Patient>{
	private UUID patientId;
    private String firstName;
    private String lastName;
    private Exposure[] exposures;
    private UUID[] diseaseIds;

    private int exposureCount = 0;
    private int diseaseCount = 0;
   
    public Patient(int maxDiseases, int maxExposures){
        if (maxDiseases<=0) {
            throw new IllegalArgumentException("maxDiseases must be greater than zero");
        }
        if (maxExposures<=0) {
            throw new IllegalArgumentException("maxExposures must be greater than zero");
        }
        this.diseaseIds =new UUID[maxDiseases];
        this.exposures =new Exposure[maxExposures];
    }

  
    public void addDiseaseId(UUID diseaseId){
        if (diseaseCount >=diseaseIds.length){
            throw new IndexOutOfBoundsException("Cannot add more disease IDs. Maximum capacity reached.");
        }
        diseaseIds[diseaseCount++] = diseaseId;
    }

   
    public void addExposure(Exposure exposure){
        if (exposureCount >=exposures.length){
            throw new IndexOutOfBoundsException("Cannot add more exposures. Maximum capacity reached.");
        }
        exposures[exposureCount++]=exposure;
    }

    
    public UUID getPatientId(){
        return patientId;
    }

    public void setPatientId(UUID patientId){
        this.patientId = patientId;
    }

    public String getFirstName(){
        return firstName;
    }

    public void setFirstName(String firstName){
        this.firstName = firstName;
    }

    public String getLastName(){
        return lastName;
    }

    public void setLastName(String lastName){
        this.lastName = lastName;
    }

    public Exposure[] getExposures(){
        return exposures;
    }

    public UUID[] getDiseaseIds(){
        return diseaseIds;
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (o==null || getClass()!=o.getClass()) return false;
        Patient patient = (Patient) o;
        return Objects.equals(patientId, patient.patientId);
    }

    @Override
    public int hashCode(){
        return Objects.hash(patientId);
    }

    @Override
    public String toString() {
        return "Patient : " +"patientId=" + patientId +", firstName='"+firstName +",  lastName=' " + lastName + '\'' +
                ", diseaseIds=" + Arrays.toString(diseaseIds) +
                ", exposures=" + Arrays.toString(exposures) ;
                
    }

    @Override
    public int compareTo(Patient other){
        int lastCmp=this.lastName.compareToIgnoreCase(other.lastName);
        if (lastCmp != 0) {
            return lastCmp;
        }
        return this.firstName.compareToIgnoreCase(other.firstName);
    }
}
