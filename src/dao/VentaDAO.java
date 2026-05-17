package dao;

import conexion.Conexion;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

public class VentaDAO {

    public void registrarVenta(

            int clienteId,
            int cajeroId,
            int cajaId,
            int productoId,
            int cantidad,
            String metodoPago,
            double montoPagado,
            double cambio

    ) {

        String sql =
                "{CALL registrar_venta(?, ?, ?, ?, ?, ?, ?, ?)}";

        try (

                Connection conexion =
                        Conexion.getConexion();

                CallableStatement cs =
                        conexion.prepareCall(sql)

        ) {

            cs.setInt(1, clienteId);

            cs.setInt(2, cajeroId);

            cs.setInt(3, cajaId);

            cs.setInt(4, productoId);

            cs.setInt(5, cantidad);

            cs.setString(6, metodoPago);

            cs.setDouble(7, montoPagado);

            cs.setDouble(8, cambio);

            cs.execute();

            System.out.println(
                    "Venta registrada en MySQL"
            );

        } catch (SQLException e) {

            System.out.println(
                    "Error registrando venta: "
                    + e.getMessage()
            );
        }
    }
}