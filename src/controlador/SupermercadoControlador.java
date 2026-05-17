package controlador;

import dao.ProductoDAO;

import hilos.CajeraRunnable;

import java.util.ArrayList;

import javax.swing.JTextArea;

import modelo.Cajero;
import modelo.Cliente;
import modelo.Producto;

import util.CajaConsola;

import dao.ConsultaDAO;

import javax.swing.JTable;

public class SupermercadoControlador {

    public void iniciarSimulacion(

            JTextArea txtCaja1,
            JTextArea txtCaja2,
            JTextArea txtCaja3,
            JTextArea txtCaja4
    ) {

        ProductoDAO productoDAO =
                new ProductoDAO();

        ArrayList<Producto> productos =
                productoDAO.listarProductos();

        if (productos.isEmpty()) {

            return;
        }

        txtCaja1.setText("");
        txtCaja2.setText("");
        txtCaja3.setText("");
        txtCaja4.setText("");

        CajaConsola consola1 =
                new CajaConsola(txtCaja1);

        CajaConsola consola2 =
                new CajaConsola(txtCaja2);

        CajaConsola consola3 =
                new CajaConsola(txtCaja3);

        CajaConsola consola4 =
                new CajaConsola(txtCaja4);

        // CLIENTE 1
        Cliente cliente1 =
                new Cliente();

        cliente1.setClienteId(1);

        cliente1.setNombre("Juan");

        cliente1.agregarProducto(
                productos.get(0)
        );

        cliente1.agregarProducto(
                productos.get(1)
        );

        // CLIENTE 2
        Cliente cliente2 =
                new Cliente();

        cliente2.setClienteId(2);

        cliente2.setNombre("Maria");

        cliente2.agregarProducto(
                productos.get(2)
        );

        cliente2.agregarProducto(
                productos.get(3)
        );

        // CLIENTE 3
        Cliente cliente3 =
                new Cliente();

        cliente3.setClienteId(3);

        cliente3.setNombre("Carlos");

        cliente3.agregarProducto(
                productos.get(4)
        );

        // CLIENTE 4
        Cliente cliente4 =
                new Cliente();

        cliente4.setClienteId(4);

        cliente4.setNombre("Luisa");

        cliente4.agregarProducto(
                productos.get(5)
        );

        // CAJEROS
        Cajero cajero1 =
                new Cajero();

        cajero1.setCajeroId(1);

        cajero1.setNombre("Laura");

        Cajero cajero2 =
                new Cajero();

        cajero2.setCajeroId(2);

        cajero2.setNombre("Andres");

        Cajero cajero3 =
                new Cajero();

        cajero3.setCajeroId(3);

        cajero3.setNombre("Camilo");

        Cajero cajero4 =
                new Cajero();

        cajero4.setCajeroId(4);

        cajero4.setNombre("Paula");

        // RUNNABLES
        Thread hilo1 =
                new Thread(
                        new CajeraRunnable(
                                cajero1,
                                cliente1,
                                consola1
                        )
                );

        Thread hilo2 =
                new Thread(
                        new CajeraRunnable(
                                cajero2,
                                cliente2,
                                consola2
                        )
                );

        Thread hilo3 =
                new Thread(
                        new CajeraRunnable(
                                cajero3,
                                cliente3,
                                consola3
                        )
                );

        Thread hilo4 =
                new Thread(
                        new CajeraRunnable(
                                cajero4,
                                cliente4,
                                consola4
                        )
                );

        hilo1.start();

        hilo2.start();

        hilo3.start();

        hilo4.start();
    }
    
    public void realizarConsulta(

        String consulta,

        JTable tabla
    ) {

        ConsultaDAO dao =
                new ConsultaDAO();

        switch (consulta) {

            case "Ventas":

                dao.cargarVentas(tabla);

                break;

            case "Productos":

                dao.cargarProductos(tabla);

                break;

            case "Clientes":

                dao.cargarClientes(tabla);

                break;

            case "Productos Agotados":

                dao.cargarProductosAgotados(tabla);

                break;
        }
    }
}