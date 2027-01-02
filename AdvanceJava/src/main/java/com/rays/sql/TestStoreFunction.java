package com.rays.sql;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Types;

public class TestStoreFunction {

    public static void main(String[] args) throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection conn = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/rays", "root", "root");

        CallableStatement call = conn.prepareCall(
            "{? = CALL squareNum(?)}");

        call.registerOutParameter(1, Types.INTEGER);

        call.setInt(2, 5);

        call.execute();

        System.out.println("Square: " + call.getInt(1));

        call.close();
        conn.close();
    }
}