package springcrud.test;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
public class StudentController {
    private final List<Student> studentList = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong();


    @GetMapping("/add")
    public String addStudent(@RequestParam String name,@RequestParam String email){
        Student student = new Student(name,email);
        student.setId(counter.incrementAndGet());
        studentList.add(student);
        return "Student added successfully";
    }

    @GetMapping("/students")
    public List<Student> GetStudent(){
        return studentList;
    }

    @GetMapping("/update")
    public String updateStudent(@RequestParam Long id, @RequestParam String name, @RequestParam String email){
        for(Student student:studentList){
            if(student.getId().equals(id)){
                student.setName(name);
                student.setEmail(email);
                return "Details updated successfully";
            }
        }
        return "Error check your id";
    }
    @GetMapping("/delete")
    public String deleteStudent(@RequestParam Long id){
        boolean removed = studentList.removeIf(student -> student.getId().equals(id));
        if(removed){
            return "Details deleted successfully";
        }
        return "Error while deleting check your id";
    }

}
