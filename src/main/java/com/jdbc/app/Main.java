package com.jdbc.app;

import com.jdbc.dao.ConnectDB;
import com.jdbc.model.Libro;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        ConnectDB cdb = new ConnectDB();

        try(Connection con = cdb.connect();){
        //cdb.insertarPrestamo(con,1,"Samuel Gil", LocalDate.now().toString(), true);
        //cdb.insertarLibro(con,"Hola purta", "John Colon", 1986, 0)
        //cdb.readAllBook(con).forEach(System.out::println);
        Libro libro = cdb.findBook(con, 1);
        System.out.println(libro);
        } catch (SQLException e) {
            System.err.println("Error en la conexión " + e.getMessage());
            e.printStackTrace();
        }
    }
}
