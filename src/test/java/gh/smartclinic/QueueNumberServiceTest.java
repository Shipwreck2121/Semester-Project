/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gh.smartclinic;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class QueueNumberServiceTest {

    @Test
    void generatesFirstQueueNumberAsOne() {
        QueueNumberService service = new QueueNumberService();

        assertEquals(1, service.generateNextNumber());
    }
    @Test
void generatesConsecutiveQueueNumbers() {
    QueueNumberService service = new QueueNumberService();

    assertEquals(1, service.generateNextNumber());
    assertEquals(2, service.generateNextNumber());
    assertEquals(3, service.generateNextNumber());
}
}
