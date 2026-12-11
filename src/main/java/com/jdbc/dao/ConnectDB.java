package com.jdbc.dao;


import com.jdbc.model.Libro;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConnectDB {
    private final String URL = "jdbc:sqlite:biblioteca.db";

    public Connection connect () throws SQLException {
        Connection con = DriverManager.getConnection(URL);
        try (Statement statement = con.createStatement()) {
            statement.execute("PRAGMA foreign_keys = ON");
        }
        System.out.println("Conexión establecida");
        return con;
    }
    public boolean insertarLibro (Connection conn,
                                 String titulo,
                                 String autor,
                                 int anio,
                                 int disponible) throws SQLException {
        int count = 0;
        try (Statement st = conn.createStatement()){
            String sql = "INSERT INTO libros (titulo, autor, anio, disponible)" +
                    "VALUES ('" + titulo +"','" + st.enquoteLiteral(autor) + "'," + anio + "," + disponible + ")";
            count = st.executeUpdate(sql);
            System.out.println("Numero de filas aceptadas " + count);

        }

        return count > 0;

    }
    public boolean insertarPrestamo (Connection conn,
                                 int libro_id,
                                 String lector,
                                 String fecha,
                                 boolean devuelto) throws SQLException {
        int count = 0;
            String sql = """
                    INSERT INTO prestamos (libro_id,lector,fecha,devuelto)
                    VALUES (?,?,?,?)
                    """;//esats usando la contabilidad de SQL que empieza dese 1
        try (PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1,libro_id);
            ps.setString(2,lector);
            ps.setString(3,fecha);
            ps.setInt(4,((devuelto)?1:0));
            count = ps.executeUpdate();
        }

        return count > 0;
    }

    public List<Libro> readAllBook (Connection conn) throws SQLException {
        List<Libro> libros = new ArrayList<>();
        try (Statement st = conn.createStatement()) {
            ResultSet rs = st.executeQuery("SELECT * FROM libros");
            while (rs.next()) {
                Libro lib = new Libro(rs.getInt(1),
                        rs.getString("titulo"),
                        rs.getString(3),
                        rs.getInt("anio"),
                        rs.getInt("disponible"));
                libros.add(lib);
            }
        }
        return libros;
    }
    public Libro findBook(Connection conn, int id) throws SQLException {
        Libro libro = null;
        String sql = """
                SELECT * FROM libros WHERE ID = ?;
                """;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setObject(1, id, Types.INTEGER);
            ResultSet rs = ps.executeQuery();
            libro = new Libro(rs.getInt(1),
                    rs.getString("titulo"),
                    rs.getString(3),
                    rs.getInt("anio"),
                    rs.getInt("disponible"));
        }
        return libro;
    }
}
