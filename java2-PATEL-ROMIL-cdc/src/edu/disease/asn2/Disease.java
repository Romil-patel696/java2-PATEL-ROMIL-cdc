package edu.disease.asn2;

import java.util.Objects;
import java.util.UUID;


public abstract class Disease{
    private UUID diseaseId;
    private String name;

  
    public UUID getDiseaseId(){
        return diseaseId;
    }

  
    public void setDiseaseId(UUID diseaseId){
        this.diseaseId = diseaseId;
    }

    
    public String getName(){
        return name;
    }

   
    public void setName(String name){
        this.name = name;
    }

    
    public abstract String[] getExamples();

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof Disease)) return false;
        Disease disease = (Disease) o;
        return Objects.equals(diseaseId, disease.diseaseId);
    }

    @Override
    public int hashCode(){
        return Objects.hash(diseaseId);
    }

    @Override
    public String toString(){
        return "Disease{" +
                "diseaseId=" + diseaseId +
                ", name='" + name + '\'' +
                '}';
    }
}
