package springboot.ex02;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import springboot.ex02.model.Book;

import com.fasterxml.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class Ex02ApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void contextLoads() {
    }

    @Test
    void getAllBooks_shouldReturn200() throws Exception {
        mockMvc.perform(get("/api/books"))
                .andExpect(status().isOk());
    }

    @Test
    void getById_shouldReturn200WhenFound() throws Exception {
        String body = """
                {
                  "title": "Clean Code",
                  "author": "Robert C. Martin",
                  "price": 18.5
                }
                """;

        MvcResult createResult = mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated());

        Book created = objectMapper.readValue(createResult.andReturn().getResponse().getContentAsString(), Book.class);

        mockMvc.perform(get("/api/books/" + created.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(created.getId()))
                .andExpect(jsonPath("$.title").value("Clean Code"));
    }

    @Test
    void getById_shouldReturn404WhenMissing() throws Exception {
        mockMvc.perform(get("/api/books/99999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void create_shouldReturn201() throws Exception {
        String body = """
                {
                  "title": "Domain-Driven Design",
                  "author": "Eric Evans",
                  "price": 22.0
                }
                """;

        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.title").value("Domain-Driven Design"));
    }

    @Test
    void update_shouldReturn200WhenFound() throws Exception {
        String createBody = """
                {
                  "title": "Refactoring",
                  "author": "Martin Fowler",
                  "price": 30.0
                }
                """;
        String updateBody = """
                {
                  "title": "Refactoring 2nd",
                  "author": "Martin Fowler",
                  "price": 35.0
                }
                """;

        MvcResult createResult = mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(createBody))
                .andExpect(status().isCreated());

        Book created = objectMapper.readValue(createResult.andReturn().getResponse().getContentAsString(), Book.class);

        mockMvc.perform(put("/api/books/" + created.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updateBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(created.getId()))
                .andExpect(jsonPath("$.title").value("Refactoring 2nd"))
                .andExpect(jsonPath("$.price").value(35.0));
    }

    @Test
    void update_shouldReturn404WhenMissing() throws Exception {
        String updateBody = """
                {
                  "title": "Unknown",
                  "author": "Unknown",
                  "price": 10.0
                }
                """;

        mockMvc.perform(put("/api/books/99999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updateBody))
                .andExpect(status().isNotFound());
    }

    @Test
    void delete_shouldReturn204WhenFound() throws Exception {
        String body = """
                {
                  "title": "Delete Me",
                  "author": "Temp",
                  "price": 10.0
                }
                """;

        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated());

        mockMvc.perform(delete("/api/books/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void delete_shouldReturn404WhenMissing() throws Exception {
        mockMvc.perform(delete("/api/books/99999"))
                .andExpect(status().isNotFound());
    }
}
