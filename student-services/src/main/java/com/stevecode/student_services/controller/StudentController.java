package com.stevecode.student_services.controller;

import com.stevecode.student_services.model.StudentModel;
import com.stevecode.student_services.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/std")
public class StudentController {


    @Autowired
    private StudentRepo studentRepo;


    @PostMapping
    private String InsertData(@RequestBody StudentModel studentModel){
        studentRepo.save(studentModel);
        return "success";
    }

    @GetMapping
    private List<StudentModel> findAll(){
        return studentRepo.findAll();
    }


}
