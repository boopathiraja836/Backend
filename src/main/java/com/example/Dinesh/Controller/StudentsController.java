package com.example.Dinesh.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.Dinesh.Model.StudentModel;
import com.example.Dinesh.Service.StudentsInterface;



@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "http://localhost:5173")

public class StudentsController {

    @Autowired
    private StudentsInterface demo;

    @GetMapping("/{id}")
    public Optional<StudentModel> newdata(@PathVariable int id) {
        return demo.getbyid(id);
    }

    @GetMapping("/all")
    public List<StudentModel>getAllStudentModels(){
        return demo.getAllData();
    }
    
    @PostMapping("/post")
    public StudentModel newdatas(@RequestBody StudentModel student) {
      return demo.save(student);
        
    }

    @DeleteMapping("/{id}")
    public String datanew(@PathVariable int id ){
        return demo.deleteById(id);
        
    }

    @DeleteMapping("/all")
    public String datanew(@RequestBody String alls){
       return demo.deleteall();
    }
}