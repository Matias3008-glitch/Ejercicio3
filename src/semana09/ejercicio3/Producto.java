
package semana09.ejercicio3;

public class Producto {
    private double precio; 
    private String estado;
    private Categoria categoria;

    public Producto() {
    }

    public Producto(double precio, String estado, Categoria categoria) {
        this.precio = precio;
        this.estado = estado;
        this.categoria = categoria;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
    
}
