package lk.ousl.api.service;

import lk.ousl.api.dto.StudentDto;
import lk.ousl.api.model.Student;
import lk.ousl.api.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService implements IStudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Student createStudent(StudentDto studentDto) {
        Student student = new Student(studentDto.getName(), studentDto.getCourse());
        return studentRepository.save(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    @Override
    public boolean updateStudent(Long id, StudentDto studentDto) {
        Student existingStudent = getStudentById(id);
        if (existingStudent == null) {
            return false;
        }
        existingStudent.setName(studentDto.getName());
        existingStudent.setCourse(studentDto.getCourse());
        studentRepository.save(existingStudent);
        return true;
    }

    @Override
    public boolean deleteStudent(Long id) {
        Student existingStudent = getStudentById(id);
        if (existingStudent == null) {
            return false;
        }
        studentRepository.deleteById(id);
        return true;
    }
}