
package semana09.ejercicio3;

public class PedidoDetalle {
    private double importe; 
    private int cantidad;

    private Pedido pedido;

    private Producto producto;

    public PedidoDetalle() {
    }

    public PedidoDetalle(double importe, int cantidad, Pedido pedido, Producto producto) {
        this.importe = importe;
        this.cantidad = cantidad;
        this.pedido = pedido;
        this.producto = producto;
    }

    public double getImporte() {
        return importe;
    }

    public void setImporte(double importe) {
        this.importe = importe;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }
    
}
