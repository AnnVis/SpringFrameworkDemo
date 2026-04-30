package unitask.spring.demo.Service;

import unitask.spring.demo.Model.Student;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    private final List<Student> students = new ArrayList<>();

    public List<Student> getAll() {
        return students;
    }

    public Student addStudent(Student student) {
        students.add(student);
        return student;
    }

    public Student getById(Long id) {
        return students.stream()
                .filter(s -> id.equals(s.getId()))
                .findFirst()
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found")
                );
    }

    public void delete(Long id) {
        students.removeIf(s -> id.equals(s.getId()));
    }
}