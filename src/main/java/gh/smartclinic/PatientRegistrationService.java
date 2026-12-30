/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gh.smartclinic;

public class PatientRegistrationService {

    private int nextPatientId = 1;

    public Patient registerPatient(String fullName, String phoneNumber) {

        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Patient name cannot be empty.");
        }

        if (phoneNumber == null || phoneNumber.isBlank()) {
            throw new IllegalArgumentException("Phone number cannot be empty.");
        }

        Patient patient = new Patient(
            nextPatientId,
            fullName.trim(),
            phoneNumber.trim()
        );

        nextPatientId++;

        return patient;
    }
}
