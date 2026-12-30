/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gh.smartclinic;

public class Patient {

    private final int patientId;
    private final String fullName;
    private final String phoneNumber;

    public Patient(int patientId, String fullName, String phoneNumber) {
        this.patientId = patientId;
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
    }

    public int getPatientId() {
        return patientId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
}