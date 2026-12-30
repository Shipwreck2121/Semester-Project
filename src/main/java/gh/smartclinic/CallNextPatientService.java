/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gh.smartclinic;

import java.util.Comparator;
import java.util.List;

public class CallNextPatientService {

    public QueueEntry callNextPatient(List<QueueEntry> entries) {

        QueueEntry nextPatient = entries.stream()
                .filter(e -> e.getStatus() == QueueEntry.Status.WAITING)
                .min(Comparator.comparingInt(QueueEntry::getQueueNumber))
                .orElse(null);

        if (nextPatient != null) {
            nextPatient.setStatus(QueueEntry.Status.CALLED);
        }

        return nextPatient;
    }
}