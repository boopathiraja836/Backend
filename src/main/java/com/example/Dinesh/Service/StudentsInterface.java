package com.example.Dinesh.Service;



import java.util.List;
import java.util.Optional;

import com.example.Dinesh.Model.StudentModel;

public interface StudentsInterface {


//delete by id     
    String deleteById(int id);
//delete all
    String deleteall();
//get all
    List<StudentModel> getAllData();
//post save 
    StudentModel save(StudentModel student);
//get by id
    Optional<StudentModel> getbyid(int id);
   
 


}
