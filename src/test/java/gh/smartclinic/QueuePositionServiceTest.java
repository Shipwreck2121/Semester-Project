/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gh.smartclinic;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class QueuePositionServiceTest {

    @Test
    void firstWaitingPatientHasPositionOne() {
        QueuePositionService service = new QueuePositionService();

        var entries = java.util.List.of(
            new QueueEntry(12, QueueEntry.Status.WAITING)
        );

        assertEquals(1, service.positionOf(12, entries));
    }

    @Test
    void positionUsesQueueNumberOrderAndIgnoresNonWaitingEntries() {
        var entries = java.util.List.of(
            new QueueEntry(14, QueueEntry.Status.WAITING),
            new QueueEntry(11, QueueEntry.Status.WAITING),
            new QueueEntry(10, QueueEntry.Status.SERVED),
            new QueueEntry(12, QueueEntry.Status.WAITING)
        );

        QueuePositionService service = new QueuePositionService();

        assertEquals(2, service.positionOf(12, entries));
    }

    @Test
    void returnsZeroWhenPatientIsNotWaiting() {
        var entries = java.util.List.of(
            new QueueEntry(11, QueueEntry.Status.WAITING),
            new QueueEntry(12, QueueEntry.Status.CALLED),
            new QueueEntry(13, QueueEntry.Status.CANCELLED)
        );

        QueuePositionService service = new QueuePositionService();

        assertEquals(0, service.positionOf(12, entries));
        assertEquals(0, service.positionOf(13, entries));
        assertEquals(0, service.positionOf(99, entries));
    }
    @Test
void servedPatientsDoNotAffectWaitingPatientPosition() {
    var entries = java.util.List.of(
        new QueueEntry(10, QueueEntry.Status.SERVED),
        new QueueEntry(11, QueueEntry.Status.WAITING),
        new QueueEntry(12, QueueEntry.Status.SERVED),
        new QueueEntry(13, QueueEntry.Status.WAITING)
    );

    QueuePositionService service = new QueuePositionService();

    assertEquals(2, service.positionOf(13, entries));
}
@Test
void calledPatientsDoNotAffectWaitingPatientPosition() {
    var entries = java.util.List.of(
        new QueueEntry(10, QueueEntry.Status.CALLED),
        new QueueEntry(11, QueueEntry.Status.WAITING),
        new QueueEntry(12, QueueEntry.Status.CALLED),
        new QueueEntry(13, QueueEntry.Status.WAITING)
    );

    QueuePositionService service = new QueuePositionService();

    assertEquals(2, service.positionOf(13, entries));
}
}