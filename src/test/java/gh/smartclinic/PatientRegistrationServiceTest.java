/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gh.smartclinic;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PatientRegistrationServiceTest {

    @Test
    void registersPatientWithCorrectDetails() {
        PatientRegistrationService service = new PatientRegistrationService();

        Patient patient = service.registerPatient(
            "John Mensah", "0241234567"
        );

        assertEquals("John Mensah", patient.getFullName());
        assertEquals("0241234567", patient.getPhoneNumber());
    }

    @Test
    void generatesUniquePatientIds() {
        PatientRegistrationService service = new PatientRegistrationService();

        Patient first = service.registerPatient("John Mensah", "0241234567");
        Patient second = service.registerPatient("Mary Owusu", "0201234567");

        assertNotEquals(first.getPatientId(), second.getPatientId());
    }

    @Test
    void rejectsEmptyPatientName() {
        PatientRegistrationService service = new PatientRegistrationService();

        assertThrows(IllegalArgumentException.class, () ->
            service.registerPatient("", "0241234567")
        );
    }
}
