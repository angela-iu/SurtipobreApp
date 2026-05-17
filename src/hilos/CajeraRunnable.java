package hilos;

import dao.VentaDAO;

import modelo.Cajero;
import modelo.Cliente;
import modelo.Producto;

import util.CajaConsola;

public class CajeraRunnable implements Runnable {

    private Cajero cajero;

    private Cliente cliente;

    private CajaConsola consola;

    public CajeraRunnable(
            Cajero cajero,
            Cliente cliente,
            CajaConsola consola
    ) {

        this.cajero = cajero;

        this.cliente = cliente;

        this.consola = consola;
    }

    @Override
    public void run() {

        double totalCompra = 0;

        int tiempoTotal = 0;

        consola.escribir(
                "CAJERO: "
                + cajero.getNombre()
        );

        consola.escribir(
                "CLIENTE: "
                + cliente.getNombre()
        );

        consola.escribir(
                "Procesando compra..."
        );

        consola.escribir("");

        for (
                Producto producto
                : cliente.getProductos()
        ) {

            consola.escribir(
                    "Producto: "
                    + producto.getNombre()
            );

            consola.escribir(
                    "Precio: $"
                    + producto.getPrecio()
            );

            consola.escribir(
                    "Tiempo: "
                    + producto.getTiempoProcesamiento()
                    + " segundos"
            );

            consola.escribir("");

            try {

                Thread.sleep(
                        producto.getTiempoProcesamiento()
                        * 1000
                );

            } catch (
                    InterruptedException e
            ) {

                consola.escribir(
                        "Error hilo"
                );
            }

            VentaDAO ventaDAO =
                    new VentaDAO();

            ventaDAO.registrarVenta(
                    cliente.getClienteId(),
                    cajero.getCajeroId(),
                    1,
                    producto.getProductoId(),
                    1,
                    "EFECTIVO",
                    producto.getPrecio(),
                    0
            );

            totalCompra +=
                    producto.getPrecio();

            tiempoTotal +=
                    producto.getTiempoProcesamiento();
        }

        consola.escribir(
                "TOTAL: $"
                + totalCompra
        );

        consola.escribir(
                "Tiempo Total: "
                + tiempoTotal
                + " segundos"
        );

        consola.escribir("");

        consola.escribir(
                "VENTA FINALIZADA"
        );
    }
}