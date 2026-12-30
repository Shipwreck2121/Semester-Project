/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gh.smartclinic;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

class CallNextPatientServiceTest {

    @Test
    void callsPatientWithLowestWaitingQueueNumber() {
        QueueEntry first = new QueueEntry(12, QueueEntry.Status.WAITING);
        QueueEntry second = new QueueEntry(10, QueueEntry.Status.WAITING);
        QueueEntry third = new QueueEntry(15, QueueEntry.Status.WAITING);

        CallNextPatientService service = new CallNextPatientService();

        QueueEntry called = service.callNextPatient(
            List.of(first, second, third)
        );

        assertEquals(10, called.getQueueNumber());
        assertEquals(QueueEntry.Status.CALLED, called.getStatus());
    }

    @Test
    void returnsNullWhenNobodyIsWaiting() {
        QueueEntry patient = new QueueEntry(10, QueueEntry.Status.CALLED);

        CallNextPatientService service = new CallNextPatientService();

        QueueEntry called = service.callNextPatient(List.of(patient));

        assertNull(called);
    }
}
