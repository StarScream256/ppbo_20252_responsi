/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;
import java.sql.*;
import database.DatabaseConnection;
import view.ViewKaryawan;
import controller.KaryawanController;
import model.KaryawanDAO;

/**
 * 123240063_Muhammad Arif Hermawan
 * 
 */
public class Main {
    public static void main(String[] args) {
        KaryawanDAO dao = new KaryawanDAO();
        ViewKaryawan view = new ViewKaryawan();
        new KaryawanController(view, dao);
        System.out.println("test 2");
    }
}
