package com.test.demo.Managment;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import com.test.demo.Entities.*;

@Repository("CRUDEstudiante")
public interface EstudianteManagment extends CrudRepository<EstudianteEntity,Integer>{

}
