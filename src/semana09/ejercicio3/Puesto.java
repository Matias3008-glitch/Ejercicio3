
package semana09.ejercicio3;

import java.util.ArrayList;
import java.util.List;

public class Puesto {
    private String descripcion;
    private double sueldo; 
    
   
    private List<Personal> empleados;

    public Puesto() {
        this.empleados = new ArrayList<>();
 }

    public Puesto(String descripcion, double sueldo, List<Personal> empleados) {
        this.descripcion = descripcion;
        this.sueldo = sueldo;
        this.empleados = empleados;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    public List<Personal> getEmpleados() {
        return empleados;
    }

    public void setEmpleados(List<Personal> empleados) {
        this.empleados = empleados;
    }
    
}
