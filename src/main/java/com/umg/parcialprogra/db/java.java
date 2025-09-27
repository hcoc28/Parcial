package com.umg.parcialprogra.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class java {
    private static final String URL =
        "jdbc:sqlserver://EDUARDO\\MSSQLSERVER01;databaseName=Registro_Medico;encrypt=true;trustServerCertificate=true";
    private static final String USER = "sa";   // o 'sa'
    private static final String PASS = "herberthchon08";

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
