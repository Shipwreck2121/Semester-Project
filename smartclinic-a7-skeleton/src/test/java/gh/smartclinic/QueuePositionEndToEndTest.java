package gh.smartclinic;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class QueuePositionEndToEndTest {
    @Autowired private MockMvc mvc;
    @Autowired private QueueEntryRepository repository;

    @Test
    void requestTravelsThroughControllerServiceRepositoryAndDatabase() throws Exception {
        repository.deleteAllInBatch();
repository.flush();
        repository.save(new QueueEntry(10, QueueEntry.Status.WAITING));
        repository.save(new QueueEntry(12, QueueEntry.Status.WAITING));
        repository.save(new QueueEntry(11, QueueEntry.Status.SERVED));

        mvc.perform(get("/api/queue/12/position"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.queueNumber").value(12))
            .andExpect(jsonPath("$.position").value(2));
    }
}
