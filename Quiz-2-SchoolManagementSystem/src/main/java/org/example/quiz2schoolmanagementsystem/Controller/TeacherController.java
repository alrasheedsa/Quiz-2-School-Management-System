package org.example.quiz2schoolmanagementsystem.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.quiz2schoolmanagementsystem.Api.ApiResponse;
import org.example.quiz2schoolmanagementsystem.Model.TeacherModel;
import org.example.quiz2schoolmanagementsystem.Services.TeacherServices;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/teacher")
public class TeacherController {

    private final TeacherServices teacherServices;

    @PostMapping("/add-teacher")
    public ResponseEntity<?> addTeacher(@RequestBody @Valid TeacherModel teacherModel, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getAllErrors().get(0).getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        teacherServices.addTeacher(teacherModel);
        return ResponseEntity.status(200).body(new ApiResponse("Success add teacher"));
    }

    @GetMapping("/get-teachers")
    public ResponseEntity<?> getAllTeachers(){
        return ResponseEntity.status(200).body(teacherServices.getAllTeachers());
    }

    @PutMapping("/update-teacher/{id}")
    public ResponseEntity<?> updateTeacher(@PathVariable String id, @RequestBody @Valid TeacherModel teacherModel, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getAllErrors().get(0).getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        boolean isUpdated = teacherServices.updateTeacher(id, teacherModel);

        if(isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("Success update teacher"));
        }return ResponseEntity.status(400).body(new ApiResponse("Can't find teacher"));
    }

    @DeleteMapping("/delete-teacher/{id}")
    public ResponseEntity<?> deleteTeacher(@PathVariable String id){
        boolean isDeleted = teacherServices.deleteTeacher(id);

        if (isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Success delete teacher"));
        }return ResponseEntity.status(400).body(new ApiResponse("Can't find teacher"));
    }

    @GetMapping("/get-teacher-by-id/{id}")
    public ResponseEntity<?> getTeacherById(@PathVariable String id){
        return ResponseEntity.status(200).body(teacherServices.getTeacher(id));
    }

    @GetMapping("/get-teachers-by-salary/{salary}")
    public ResponseEntity<?> getTeachersBySalary(@PathVariable double salary){
        return ResponseEntity.status(200).body(teacherServices.getTeachersSalary(salary));
    }
}
