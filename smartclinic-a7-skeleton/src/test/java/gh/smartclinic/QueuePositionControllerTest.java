

package gh.smartclinic;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class QueuePositionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private QueueEntryRepository repository;

    @Test
    void returnsQueuePositionResponse() throws Exception {

        repository.deleteAll();

        repository.save(
            new QueueEntry(10, QueueEntry.Status.WAITING)
        );

        repository.save(
            new QueueEntry(12, QueueEntry.Status.WAITING)
        );

        mockMvc.perform(
            get("/api/queue/12/position")
        )
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.queueNumber").value(12))
        .andExpect(jsonPath("$.position").value(2));
    }
}




















