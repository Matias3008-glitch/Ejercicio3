
package semana09.ejercicio3;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Personal {
    private String apellido;
    private String nombre;
    private String dni;
    private Date fechaNacimiento;
    
    private Puesto puesto;
    
    private Personal jefe;
    private List<Personal> empleadosACargo;
    
    private List<Pedido> pedidosAtendidos;

    public Personal() {
        this.empleadosACargo = new ArrayList<>();
        this.pedidosAtendidos = new ArrayList<>();
}

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public Puesto getPuesto() {
        return puesto;
    }

    public void setPuesto(Puesto puesto) {
        this.puesto = puesto;
    }

    public Personal getJefe() {
        return jefe;
    }

    public void setJefe(Personal jefe) {
        this.jefe = jefe;
    }

    public List<Personal> getEmpleadosACargo() {
        return empleadosACargo;
    }

    public void setEmpleadosACargo(List<Personal> empleadosACargo) {
        this.empleadosACargo = empleadosACargo;
    }

    public List<Pedido> getPedidosAtendidos() {
        return pedidosAtendidos;
    }

    public void setPedidosAtendidos(List<Pedido> pedidosAtendidos) {
        this.pedidosAtendidos = pedidosAtendidos;
    }
}
