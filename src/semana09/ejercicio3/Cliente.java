
package semana09.ejercicio3;

import java.util.ArrayList;
import java.util.List;

public abstract class Cliente {
    private String direccion;
    private String telefono;
    private String email;
    
    // Relación: Un cliente realiza varios pedidos (1..n)
    private List<Pedido> pedidos;

    public Cliente() {
        this.pedidos = new ArrayList<>();
 }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }

    public void setPedidos(List<Pedido> pedidos) {
        this.pedidos = pedidos;
    }
}
