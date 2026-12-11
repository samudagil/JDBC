package com.jdbc.dao;


import com.jdbc.model.Libro;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConnectDB {
    private final String URL = "jdbc:sqlite:biblioteca.db";

    public Connection connect () throws SQLException {
        Connection conn = DriverManager.getConnection(URL);
        System.out.println("Conección establecida :)");
        return conn;
    }
    public boolean insertarLibro (Connection conn,
                                 String titulo,
                                 String autor,
                                 int anio,
                                 int disponible) throws SQLException {
        int count = 0;
        try (Statement st = conn.createStatement()){
            String sql = "INSERT INTO libros (titulo, autor, anio, disponible)" +
                    "VALUES ('" + titulo +"','" +  autor + "'," + anio + "," + disponible + ")";
            count = st.executeUpdate(sql);
            System.out.println("Numero de filas aceptadas " + count);
        }

        return count > 0;
    }
}
