/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gh.smartclinic;

import org.springframework.stereotype.Service;

@Service
public class QueueRegistrationService {

    private final QueueEntryRepository repository;

    public QueueRegistrationService(QueueEntryRepository repository) {
        this.repository = repository;
    }

    public QueueEntry registerQueueEntry(int queueNumber) {

        if (queueNumber <= 0) {
            throw new IllegalArgumentException(
                "Queue number must be positive"
            );
        }

        QueueEntry entry = new QueueEntry(
            queueNumber,
            QueueEntry.Status.WAITING
        );

        return repository.save(entry);
    }
}