

package gh.smartclinic;

import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/queue")
public class QueuePositionController {

    private final QueuePositionService positionService;
    private final QueueRegistrationService registrationService;

    public QueuePositionController(
            QueuePositionService positionService,
            QueueRegistrationService registrationService) {

        this.positionService = positionService;
        this.registrationService = registrationService;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> registerQueueEntry(
            @RequestBody Map<String, Integer> request) {

        Integer queueNumber = request.get("queueNumber");

        if (queueNumber == null || queueNumber <= 0) {
            return ResponseEntity.badRequest().build();
        }

        QueueEntry entry =
                registrationService.registerQueueEntry(queueNumber);

        return ResponseEntity.ok(Map.of(
                "message", "Queue entry registered successfully",
                "queueNumber", entry.getQueueNumber(),
                "status", entry.getStatus().name()
        ));
    }

    @GetMapping("/{queueNumber}/position")
    public ResponseEntity<Map<String, Integer>> position(
            @PathVariable int queueNumber) {

        if (queueNumber <= 0) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(Map.of(
                "queueNumber", queueNumber,
                "position", positionService.positionOf(queueNumber)
        ));
    }
}