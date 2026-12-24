package com.example.demo.Controller;

import com.example.demo.Api.ApiResponse;
import com.example.demo.Model.Teacher;
import com.example.demo.Service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/teacher")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;

    @GetMapping("/get")
    public ResponseEntity<?> getTeachers() {
        ArrayList<Teacher> result = teacherService.getTeachers();
        return ResponseEntity.status(200).body(result);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addTeacher(@RequestBody @Valid Teacher teacher, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        teacherService.addTeacher(teacher);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateTeacher(@PathVariable String id, @RequestBody @Valid Teacher teacher, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean result = teacherService.updateTeacher(id, teacher);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher updated"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteTeacher(@PathVariable String id) {
        boolean result = teacherService.deleteTeacher(id);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher deleted"));
    }

    @GetMapping("/getTeacherById/{id}")
    public ResponseEntity<?> getTeacherById(@PathVariable String id) {
        Teacher result = teacherService.getTeacherById(id);
        if (result != null) {
            return ResponseEntity.status(200).body(result);
        }
        return ResponseEntity.status(400).body(new ApiResponse("Not Found"));
    }

    @GetMapping("/getTeacherBySalary/{salary}")
    public ResponseEntity<?> getTeacherBySalary(@PathVariable int salary) {
        ArrayList<Teacher> result = teacherService.getTeacherBySalary(salary);
        if (!result.isEmpty()) {
            return ResponseEntity.status(200).body(result);
        }
        return ResponseEntity.status(400).body(new ApiResponse("Not Found"));
    }
}
