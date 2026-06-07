package org.example.DAO.interfaces;

import org.example.models.EmpleadoEncargado;
import org.example.models.Persona;

import java.util.List;

public interface EmpleadoEncargadoDAO {

    public EmpleadoEncargado guardarEmpleadoEncargado(EmpleadoEncargado empleadoEncargado);

    public List<EmpleadoEncargado> obtenerTodosLosEmpleados();

    public EmpleadoEncargado buscarEmpleadoEncargadoPorNombre(String username);

    public EmpleadoEncargado obtenerEmpleadoEncargadoPorDNI(int dni);

    public void actualizarEmpleadoEncargado(EmpleadoEncargado empleadoEncargado, int dni );

    public void borrarEmpleadoEncargado(int dni) ;

    public EmpleadoEncargado autenticar(String username, String password);
}
