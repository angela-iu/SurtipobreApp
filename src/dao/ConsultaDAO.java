package dao;

import conexion.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class ConsultaDAO {

    public void cargarVentas(
            JTable tabla
    ) {

        String sql =
                """
                SELECT
                venta_id,
                total_venta,
                fecha
                FROM venta
                """;

        cargarTabla(
                tabla,
                sql,
                new String[]{
                    "ID",
                    "TOTAL",
                    "FECHA"
                }
        );
    }

    public void cargarProductos(
            JTable tabla
    ) {

        String sql =
                """
                SELECT
                producto_id,
                nombre,
                precio,
                stock
                FROM producto
                """;

        cargarTabla(
                tabla,
                sql,
                new String[]{
                    "ID",
                    "PRODUCTO",
                    "PRECIO",
                    "STOCK"
                }
        );
    }

    public void cargarClientes(
            JTable tabla
    ) {

        String sql =
                """
                SELECT
                cliente_id,
                nombre,
                puntos
                FROM cliente
                """;

        cargarTabla(
                tabla,
                sql,
                new String[]{
                    "ID",
                    "CLIENTE",
                    "PUNTOS"
                }
        );
    }

    public void cargarProductosAgotados(
            JTable tabla
    ) {

        String sql =
                """
                SELECT
                producto_id,
                nombre,
                stock
                FROM producto
                WHERE stock = 0
                """;

        cargarTabla(
                tabla,
                sql,
                new String[]{
                    "ID",
                    "PRODUCTO",
                    "STOCK"
                }
        );
    }

    private void cargarTabla(

            JTable tabla,

            String sql,

            String[] columnas
    ) {

        DefaultTableModel modelo =
                new DefaultTableModel();

        for (String columna : columnas) {

            modelo.addColumn(columna);
        }

        try (

                Connection conexion =
                        Conexion.getConexion();

                PreparedStatement ps =
                        conexion.prepareStatement(sql);

                ResultSet rs =
                        ps.executeQuery()

        ) {

            int cantidadColumnas =
                    columnas.length;

            while (rs.next()) {

                Object[] fila =
                        new Object[
                                cantidadColumnas
                        ];

                for (
                        int i = 0;
                        i < cantidadColumnas;
                        i++
                ) {

                    fila[i] =
                            rs.getObject(i + 1);
                }

                modelo.addRow(fila);
            }

            tabla.setModel(modelo);

        } catch (Exception e) {

            System.out.println(
                    "Error consulta: "
                    + e.getMessage()
            );
        }
    }
}