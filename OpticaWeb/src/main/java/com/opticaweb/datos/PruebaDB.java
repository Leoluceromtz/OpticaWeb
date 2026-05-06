package com.OpticaWeb.datos;

import java.sql.Connection;

public class PruebaDB {

    public static void main(String[] args) {

        Connection conn = ConexionDB.conectar();

        if (conn != null) {
            System.out.println(" Conexión exitosa a la base de datos");
        } else {
            System.out.println(" Error de conexion");
        }
    }
}