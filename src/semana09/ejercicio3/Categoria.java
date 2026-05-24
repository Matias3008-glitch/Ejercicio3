
package semana09.ejercicio3;

import java.util.ArrayList;
import java.util.List;

public class Categoria {
    private String tipo;
    
    private List<Producto> productos;

    public Categoria() {
        this.productos = new ArrayList<>();
        
        
}

    public Categoria(String tipo, List<Producto> productos) {
        this.tipo = tipo;
        this.productos = productos;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }
    
}
