package modelo;

import java.util.ArrayList;

public class Cliente {

    private int clienteId;

    private String nombre;

    private ArrayList<Producto> productos;

    public Cliente() {

        productos = new ArrayList<>();
    }

    public int getClienteId() {
        return clienteId;
    }

    public void setClienteId(int clienteId) {
        this.clienteId = clienteId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Producto> getProductos() {
        return productos;
    }

    public void agregarProducto(
            Producto producto
    ) {

        productos.add(producto);
    }
}