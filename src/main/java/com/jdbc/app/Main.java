package com.jdbc.app;

import com.jdbc.dao.ConnectDB;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        ConnectDB cdb = new ConnectDB();

        try(Connection con = cdb.connect();){
            cdb.insertarLibro(con,"Hola purta", "John Colon", 1986, 0);
        } catch (SQLException e) {
            System.out.println("Error en la conexión " + e.getMessage());
        }
    }
}
