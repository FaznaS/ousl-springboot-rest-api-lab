package lk.ousl.api.service;

import lk.ousl.api.dto.StudentDto;
import lk.ousl.api.model.Student;
import java.util.List;

public interface IStudentService {
    Student createStudent(StudentDto studentDto);
    List<Student> getAllStudents();
    Student getStudentById(Long id);
    boolean updateStudent(Long id, StudentDto studentDto);
    boolean deleteStudent(Long id);
}