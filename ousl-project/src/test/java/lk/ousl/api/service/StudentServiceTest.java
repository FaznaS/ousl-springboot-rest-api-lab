package lk.ousl.api.service;

import lk.ousl.api.dto.StudentDto;
import lk.ousl.api.model.Student;
import lk.ousl.api.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    void createStudentSavesAndReturnsStudent() {
        StudentDto dto = new StudentDto();
        dto.setName("Fazna");
        dto.setCourse("Cloud Computing");

        Student savedStudent = new Student();
        savedStudent.setId(1L);
        savedStudent.setName("Fazna");
        savedStudent.setCourse("Cloud Computing");

        when(studentRepository.save(any(Student.class))).thenReturn(savedStudent);

        Student result = studentService.createStudent(dto);

        assertEquals(1L, result.getId());
        assertEquals("Fazna", result.getName());
        assertEquals("Cloud Computing", result.getCourse());
    }

    @Test
    void getAllStudentsReturnsRepositoryStudents() {
        Student student1 = new Student("Fazna", "Cloud Computing");
        Student student2 = new Student("Jane", "Introduction to AI");
        when(studentRepository.findAll()).thenReturn(List.of(student1, student2));

        List<Student> result = studentService.getAllStudents();

        assertThat(result).containsExactly(student1, student2);
        verify(studentRepository).findAll();
    }
}
