package lk.ousl.api;

import lk.ousl.api.model.Student;
import lk.ousl.api.service.IStudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
		"spring.autoconfigure.exclude="
				+ "org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration,"
				+ "org.springframework.boot.hibernate.autoconfigure.HibernateJpaAutoConfiguration,"
				+ "org.springframework.boot.data.jpa.autoconfigure.DataJpaRepositoriesAutoConfiguration"
})
@AutoConfigureMockMvc
class StudentApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private IStudentService studentService;

	@Test
	void contextLoads() {
	}

	@Test
	void createStudentReturnsCreatedStudent() throws Exception {
		Student savedStudent = new Student("Fazna", "Cloud Computing");
		savedStudent.setId(1L);
		when(studentService.createStudent(any())).thenReturn(savedStudent);

		mockMvc.perform(post("/api/students")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"name\":\"Fazna\",\"course\":\"Cloud Computing\"}"))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.id").value(1))
				.andExpect(jsonPath("$.name").value("Fazna"))
				.andExpect(jsonPath("$.course").value("Cloud Computing"));

		verify(studentService).createStudent(any());
	}

	@Test
	void getAllStudentsReturnsStudentList() throws Exception {
		List<Student> students = List.of(
				new Student("Fazna", "Cloud Computing"),
				new Student("Jane", "Introduction to AI")
		);
		when(studentService.getAllStudents()).thenReturn(students);

		mockMvc.perform(get("/api/students"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[0].name").value("Fazna"))
				.andExpect(jsonPath("$[0].course").value("Cloud Computing"))
				.andExpect(jsonPath("$[1].name").value("Jane"))
				.andExpect(jsonPath("$[1].course").value("Introduction to AI"));

		verify(studentService).getAllStudents();
	}
}
