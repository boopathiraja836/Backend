package com.example.Dinesh.Repository;




import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Dinesh.Model.StudentModel;
@Repository

public interface Studentrepository extends JpaRepository<StudentModel, Integer>{




    
}
