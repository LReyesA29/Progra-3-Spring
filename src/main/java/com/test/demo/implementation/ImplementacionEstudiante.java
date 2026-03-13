package com.test.demo.implementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.test.demo.Entities.EstudianteEntity;
import com.test.demo.Managment.EstudianteManagment;
import com.test.demo.Services.Services;

import jakarta.transaction.Transactional;

import java.util.List;


@Service("estudianteServiceImplementation")
@Transactional
public class ImplementacionEstudiante implements Services {
    // instancia encapsulada
    @Autowired
    @Qualifier("CRUDEstudiante")
    private EstudianteManagment em;

    //asociacion a una tabla
    // @Autowired
    // EstudianteEntity est;

    @Override
    public List<EstudianteEntity> listar() {
        // TODO Auto-generated method stub
        return (List<EstudianteEntity>) em.findAll();
    }

    @Override
    public EstudianteEntity crear(EstudianteEntity est) {
        // TODO Auto-generated method stub
return null;    }

    @Override
    public EstudianteEntity actualizar(int idEstudiante, EstudianteEntity est) {
        // TODO Auto-generated method stub
return null;    }

    @Override
    public void eliminar(int idEstudiante) {
        // TODO Auto-generated method stub
    }

}
