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
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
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

    @Test
    void getStudentByIdReturnsRepositoryStudent() {
        Student student = new Student("Fazna", "Cloud Computing");
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));

        Student result = studentService.getStudentById(1L);

        assertThat(result).isSameAs(student);
    }

    @Test
    void getStudentByIdReturnsStudentWhenExists() {
        Student student = new Student("Fazna", "Cloud Computing");
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));

        Student result = studentService.getStudentById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("Fazna");
        assertThat(result.getCourse()).isEqualTo("Cloud Computing");
    }

    @Test
    void getStudentByIdReturnsNullWhenStudentDoesNotExist() {
        when(studentRepository.findById(99L)).thenReturn(Optional.empty());

        assertThat(studentService.getStudentById(99L)).isNull();
    }

    @Test
    void updateStudentUpdatesExistingStudent() {
        Student existingStudent = new Student("Fazna", "Cloud Computing");
        StudentDto dto = new StudentDto();
        dto.setName("Fazna Sheriffdeen");
        dto.setCourse("Cloud Computing");
        when(studentRepository.findById(1L)).thenReturn(Optional.of(existingStudent));

        boolean updated = studentService.updateStudent(1L, dto);

        assertThat(updated).isTrue();
        assertThat(existingStudent.getName()).isEqualTo("Fazna Sheriffdeen");
        assertThat(existingStudent.getCourse()).isEqualTo("Cloud Computing");
        verify(studentRepository).save(existingStudent);
    }

    @Test
    void updateStudentReturnsFalseWhenStudentDoesNotExist() {
        StudentDto dto = new StudentDto();
        dto.setName("New Name");
        dto.setCourse("New Course");
        when(studentRepository.findById(99L)).thenReturn(Optional.empty());

        assertThat(studentService.updateStudent(99L, dto)).isFalse();
        verify(studentRepository, never()).save(any(Student.class));
    }

    @Test
    void deleteStudentDeletesExistingStudent() {
        Student existingStudent = new Student("Fazna", "Cloud Computing");
        when(studentRepository.findById(1L)).thenReturn(Optional.of(existingStudent));

        boolean deleted = studentService.deleteStudent(1L);

        assertThat(deleted).isTrue();
        verify(studentRepository).deleteById(1L);
    }

    @Test
    void deleteStudentReturnsFalseWhenStudentDoesNotExist() {
        when(studentRepository.findById(99L)).thenReturn(Optional.empty());

        assertThat(studentService.deleteStudent(99L)).isFalse();
        verify(studentRepository, never()).deleteById(any(Long.class));
    }
}
