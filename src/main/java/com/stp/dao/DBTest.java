package com.stp.dao;

import java.sql.Connection;

public class DBTest {
    public static void main(String[] args) {
        try {
            Connection con = DBConnection.getConnection();
            System.out.println("SUCCESS: Connected to MySQL!");
            con.close();
        } catch (Exception e) {
            System.out.println("FAILED: Cannot connect.");
            e.printStackTrace();
        }
    }
}
