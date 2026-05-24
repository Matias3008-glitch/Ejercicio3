
package semana09;

import semana09.ejercicio3.Categoria;
import semana09.ejercicio3.Natural;
import semana09.ejercicio3.Pedido;
import semana09.ejercicio3.PedidoDetalle;
import semana09.ejercicio3.Personal;
import semana09.ejercicio3.Producto;
import semana09.ejercicio3.Puesto;

public class Semana09 {

    public static void main(String[] args) {
        Categoria catElectronica = new Categoria();
catElectronica.setTipo("Electrónica");

Producto laptop = new Producto();
laptop.setPrecio(2500.50);
laptop.setEstado("Disponible");
laptop.setCategoria(catElectronica);

Puesto puestoVentas = new Puesto();
puestoVentas.setDescripcion("Vendedor de Tienda");
puestoVentas.setSueldo(1200.00);

Personal empleado = new Personal();
empleado.setNombre("Carlos");
empleado.setApellido("Gomez");
empleado.setDni("12345678");
empleado.setPuesto(puestoVentas);

Natural cliente = new Natural();
cliente.setNombres("Ana");
cliente.setApellidos("Perez");
cliente.setDni("87654321");
cliente.setDireccion("Av. Las Palmeras 123");

Pedido miPedido = new Pedido();
miPedido.setFecha(new java.util.Date()); 
miPedido.setEstado(true);
miPedido.setCliente(cliente);
miPedido.setPersonal(empleado);

PedidoDetalle detalle = new PedidoDetalle();
detalle.setCantidad(2);
detalle.setImporte(laptop.getPrecio() * detalle.getCantidad()); 
detalle.setProducto(laptop);
detalle.setPedido(miPedido);

miPedido.getDetalles().add(detalle);

System.out.println("========== RESUMEN DEL PEDIDO ==========");
System.out.println("Fecha de compra: " + miPedido.getFecha());
System.out.println("Cliente: " + cliente.getNombres() + " " + cliente.getApellidos());
System.out.println("Atendido por: " + miPedido.getPersonal().getNombre());
System.out.println("----------------------------------------");
System.out.println("Producto: Laptop"); 
System.out.println("Categoría: " + laptop.getCategoria().getTipo());
System.out.println("Cantidad: " + detalle.getCantidad());
System.out.println("Precio Unitario: S/ " + laptop.getPrecio());
System.out.println("----------------------------------------");
System.out.println("TOTAL A PAGAR: S/ " + detalle.getImporte());
    }
    
}
