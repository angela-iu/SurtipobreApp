package dao;

import conexion.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;

import modelo.Producto;

public class ProductoDAO {

    public ArrayList<Producto> listarProductos() {

        ArrayList<Producto> productos =
                new ArrayList<>();

        String sql =
                "SELECT * FROM producto";

        try (

                Connection conexion =
                        Conexion.getConexion();

                PreparedStatement ps =
                        conexion.prepareStatement(sql);

                ResultSet rs =
                        ps.executeQuery()

        ) {

            while (rs.next()) {

                Producto producto =
                        new Producto();

                producto.setProductoId(
                        rs.getInt("producto_id")
                );

                producto.setCodigo(
                        rs.getString("codigo")
                );

                producto.setNombre(
                        rs.getString("nombre")
                );

                producto.setPrecio(
                        rs.getDouble("precio")
                );

                producto.setStock(
                        rs.getInt("stock")
                );

                producto.setUnidadMedida(
                        rs.getString(
                                "unidad_medida"
                        )
                );

                producto.setTiempoProcesamiento(
                        (int)
                        (Math.random() * 3) + 1
                );

                productos.add(producto);
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error listando productos: "
                    + e.getMessage()
            );
        }

        return productos;
    }
}