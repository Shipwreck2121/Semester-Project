/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gh.smartclinic;

import java.util.Comparator;
import java.util.List;

public class QueuePositionService {

    public int positionOf(int queueNumber, List<QueueEntry> entries) {

        List<QueueEntry> waitingEntries = entries.stream()
                .filter(e -> e.getStatus() == QueueEntry.Status.WAITING)
                .sorted(Comparator.comparingInt(QueueEntry::getQueueNumber))
                .toList();

        for (int i = 0; i < waitingEntries.size(); i++) {
            if (waitingEntries.get(i).getQueueNumber() == queueNumber) {
                return i + 1;
            }
        }

        return 0;
    }
}