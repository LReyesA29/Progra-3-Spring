package com.test.demo.Services;

import java.util.List;
import com.test.demo.Entities.*;

public interface Services {
    public abstract List<EstudianteEntity> listar();
    public abstract EstudianteEntity crear(EstudianteEntity est);
    public abstract EstudianteEntity actualizar( int idEstudiante,EstudianteEntity est);
    public abstract void  eliminar(int idEstudiante);

}
