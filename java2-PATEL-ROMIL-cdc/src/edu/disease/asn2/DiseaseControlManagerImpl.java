package edu.disease.asn2;

import java.util.UUID;
public class DiseaseControlManagerImpl implements DiseaseControlManager {

    private Disease[] diseases;
    private Patient[] patients;
    private int diseaseCount =0;
    private int patientCount =0;

    public DiseaseControlManagerImpl(int maxDiseases, int maxPatients) {
        if (maxDiseases <= 0) {
            throw new IllegalArgumentException("maxDiseases must be greater than zero.");
        }
        if (maxPatients <= 0) {
            throw new IllegalArgumentException("maxPatients must be greater than zero.");
        }
        this.diseases = new Disease[maxDiseases];
        this.patients = new Patient[maxPatients];
    }

    @Override
    public Disease addDisease(String name, boolean infectious) {
        if (diseaseCount >= diseases.length) {
            throw new IllegalStateException("Cannot add more diseases. Capacity reached.");
        }

        Disease disease = infectious ? new InfectiousDisease() : new NonInfectiousDisease();
        disease.setDiseaseId(UUID.randomUUID());
        disease.setName(name);

        diseases[diseaseCount++] = disease;
        return disease;
    }

    @Override
    public Disease getDisease(UUID diseaseId) {
        for (int i = 0; i < diseaseCount; i++) {
            if (diseases[i].getDiseaseId().equals(diseaseId)) {
                return diseases[i];
            }
        }
        return null;
    }

    @Override
    public Patient addPatient(String firstName, String lastName, int maxDiseases, int maxExposures) {
        if (patientCount >= patients.length) {
            throw new IllegalStateException("Cannot add more patients. Capacity reached.");
        }

        Patient patient = new Patient(maxDiseases, maxExposures);
        patient.setPatientId(UUID.randomUUID());
        patient.setFirstName(firstName);
        patient.setLastName(lastName);

        patients[patientCount++] = patient;
        return patient;
    }

    @Override
    public Patient getPatient(UUID patientId) {
        for (int i = 0; i < patientCount; i++) {
            if (patients[i].getPatientId().equals(patientId)) {
                return patients[i];
            }
        }
        return null;
    }

    @Override
    public void addDiseaseToPatient(UUID patientId, UUID diseaseId) {
        Patient patient = getPatient(patientId);
        if (patient == null) {
            throw new IllegalArgumentException("Patient with ID " + patientId + " not found.");
        }

        Disease disease = getDisease(diseaseId);
        if (disease == null) {
            throw new IllegalArgumentException("Disease with ID " + diseaseId + " not found.");
        }

        patient.addDiseaseId(diseaseId);
    }

    @Override
    public void addExposureToPatient(UUID patientId, Exposure exposure) {
        Patient patient = getPatient(patientId);
        if (patient == null) {
            throw new IllegalArgumentException("Patient with ID "+patientId +"not found.");
        }

        patient.addExposure(exposure);
    }
}
