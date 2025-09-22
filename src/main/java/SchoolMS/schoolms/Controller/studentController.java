package SchoolMS.schoolms.Controller;

import SchoolMS.schoolms.Model.student;
import SchoolMS.schoolms.exception.studentNotFoundException;
import SchoolMS.schoolms.respository.studentRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("http://localhost:5173")
public class studentController {
    @Autowired
    private studentRespository repo;

    @PostMapping("/students")
    public student addStudent(@RequestBody student addStudent){
        return repo.save(addStudent);
    }
    @GetMapping("/students")
    List<student> getAllStudents(){
        return repo.findAll();
    }
    @GetMapping("/students/{id}")
    public student getStudentById(@PathVariable Long id){
        return repo.findById(id).orElseThrow(()-> new studentNotFoundException(id));
    }
    @PutMapping("/students/{id}")
    public student updateStudent(@RequestBody student newStudent, @PathVariable long id){
        return repo.findById(id)
                .map(student -> {
                    student.setName(newStudent.getName());
                    student.setEmail(newStudent.getEmail());
                    student.setAddress(newStudent.getAddress());
                    student.setPhoneNo((newStudent.getPhoneNo()));
                    return repo.save(student);
                }).orElseThrow(()->new studentNotFoundException(id));
    }
    @DeleteMapping("/students/{id}")
    public String DeleteStd(@PathVariable long id){
        if (!repo.existsById(id)) {
        throw new studentNotFoundException(id);
        }
        repo.deleteById(id);
        return "student with in "+id+"has been deleted success.";
    }
}
