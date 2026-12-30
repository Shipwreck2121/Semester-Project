/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gh.smartclinic;

public class QueueEntry {

    public enum Status {
        WAITING,
        CALLED,
        SERVED,
        CANCELLED
    }

    private final int queueNumber;
    private Status status;

    public QueueEntry(int queueNumber, Status status) {
        this.queueNumber = queueNumber;
        this.status = status;
    }

    public int getQueueNumber() {
        return queueNumber;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}