package lk.ousl.api;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(StudentController.class)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StudentRepository repository;

    private Student sample() {
        Student s = new Student("M.N.M. Naashik", "EEI6369", "Nugegoda");
        s.setId(1L);
        return s;
    }

    @Test
    void listsAllStudents() throws Exception {
        given(repository.findAll()).willReturn(List.of(sample()));
        mockMvc.perform(get("/api/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("M.N.M. Naashik"));
    }

    @Test
    void returnsOneStudent() throws Exception {
        given(repository.findById(1L)).willReturn(Optional.of(sample()));
        mockMvc.perform(get("/api/students/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.course").value("EEI6369"));
    }

    @Test
    void returnsNotFoundForMissingStudent() throws Exception {
        given(repository.findById(99L)).willReturn(Optional.empty());
        mockMvc.perform(get("/api/students/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void createsStudent() throws Exception {
        given(repository.save(any(Student.class))).willReturn(sample());
        mockMvc.perform(post("/api/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"M.N.M. Naashik\",\"course\":\"EEI6369\",\"address\":\"Nugegoda\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void updatesStudent() throws Exception {
        given(repository.findById(1L)).willReturn(Optional.of(sample()));
        given(repository.save(any(Student.class))).willReturn(sample());
        mockMvc.perform(put("/api/students/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"New Name\",\"course\":\"EEI6369\",\"address\":\"Kandy\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("M.N.M. Naashik"));
    }

    @Test
    void updateReturnsNotFound() throws Exception {
        given(repository.findById(99L)).willReturn(Optional.empty());
        mockMvc.perform(put("/api/students/99")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"X\",\"course\":\"Y\",\"address\":\"Z\"}"))
                .andExpect(status().isNotFound());
    }

    @Test
    void deletesStudent() throws Exception {
        given(repository.existsById(1L)).willReturn(true);
        mockMvc.perform(delete("/api/students/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void deleteReturnsNotFound() throws Exception {
        given(repository.existsById(99L)).willReturn(false);
        mockMvc.perform(delete("/api/students/99"))
                .andExpect(status().isNotFound());
    }
}