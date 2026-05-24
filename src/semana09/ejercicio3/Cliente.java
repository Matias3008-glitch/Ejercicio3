
package semana09.ejercicio3;

import java.util.ArrayList;
import java.util.List;

public abstract class Cliente {
    protected String direccion;
    protected String telefono;
    protected String email;
    
    // Relación: Un cliente realiza varios pedidos (1..n)
    protected List<Pedido> pedidos;

    public Cliente() {
        this.pedidos = new ArrayList<>();
 }
}
