package org.example.quiz2schoolmanagementsystem.Controller;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.quiz2schoolmanagementsystem.Api.ApiResponse;
import org.example.quiz2schoolmanagementsystem.Model.StudentModel;
import org.example.quiz2schoolmanagementsystem.Services.StudentServices;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/student")
public class StudentController {
    private final StudentServices studentServices;

    @PostMapping("/add-student")
    public ResponseEntity<?> addStudent(@RequestBody @Valid StudentModel studentModel, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getAllErrors().get(0).getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        studentServices.addStudent(studentModel);
        return ResponseEntity.status(200).body(new ApiResponse("Success add student"));
    }

    @GetMapping("/get-students")
    public ResponseEntity<?> getAllStudents(){
        return ResponseEntity.status(200).body(studentServices.getAllStudent());
    }

    @PutMapping("/update-student/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable String id, @RequestBody @Valid StudentModel studentModel, Errors errors){
        boolean isUpdated = studentServices.updateStudent(id, studentModel);

        if (isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("Success update student"));
        }return ResponseEntity.status(400).body(new ApiResponse("Can't find student"));
    }

    @DeleteMapping("/delete-student/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable String id){
        boolean isDeleted = studentServices.deleteStudent(id);

        if (isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Success delete student"));
        }return ResponseEntity.status(400).body(new ApiResponse("Can't find user"));
    }

    @GetMapping("/get-student-by-name/{name}")
    public ResponseEntity<?> getOneStudent(@PathVariable String name){
        return ResponseEntity.status(200).body(studentServices.getStudentByName(name));
    }

    @GetMapping("/get-students-by-major/{major}")
    public ResponseEntity<?> getStudentByMajor(@PathVariable String major){
        return ResponseEntity.status(200).body(studentServices.getStudentsByMajor(major));
    }

}
