/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.sql.*;
import database.DatabaseConnection;
import java.util.*;

/**
 *
 * @author Lab Informatika
 */
public class KaryawanDAO {
    private Connection connection;
    
    public KaryawanDAO() {
        this.connection = DatabaseConnection.getConnection();
    }
    
    public List<Karyawan> index() {
        List karyawans = new ArrayList<>();
        String query = "SELECT * FROM evaluasi";
        
        try {
            PreparedStatement pstmt = connection.prepareStatement(query);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Karyawan k = new Karyawan();
                k.setId(rs.getInt("id"));
                k.setNama(rs.getString("nama"));
                k.setDivisi(rs.getString("divisi"));
                k.setNilaiTarget(rs.getDouble("nilai_target"));
                k.setNilaiDisiplin(rs.getDouble("nilai_disiplin"));
                k.setNilaiInovasi(rs.getDouble("nilai_inovasi"));
                k.setNilaiAkhir(rs.getDouble("nilai_akhir"));
                k.setStatus(rs.getString("status"));
                karyawans.add(k);
            }
        } catch (SQLException e) {
            System.out.println("gagal mengambil semua data");
            e.printStackTrace();
        }
        return karyawans;
    }
    
    public void create(Karyawan k) {
        String query = "INSERT INTO evaluasi(nama, divisi, nilai_target, nilai_disiplin, nilai_inovasi, nilai_akhir, status)"
                + " VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try {
            PreparedStatement pstmt = connection.prepareStatement(query);
            pstmt.setString(1, k.getNama());
            pstmt.setString(2, k.getDivisi());
            pstmt.setDouble(3, k.getNilaiTarget());
            pstmt.setDouble(4, k.getNilaiDisiplin());
            pstmt.setDouble(5, k.getNilaiInovasi());
            pstmt.setDouble(6, k.getNilaiAkhir());
            pstmt.setString(7, k.getStatus());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("gagal menambah data");
            e.printStackTrace();
        }
    }
    
    public void update(Karyawan k) {
        String query = "UPDATE evaluasi SET nama = ?, divisi = ?, nilai_target = ?, nilai_disiplin = ?, nilai_inovasi = ?, nilai_akhir = ?, status = ? WHERE id = ?";
        
        try {
            PreparedStatement pstmt = connection.prepareStatement(query);
            pstmt.setString(1, k.getNama());
            pstmt.setString(2, k.getDivisi());
            pstmt.setDouble(3, k.getNilaiTarget());
            pstmt.setDouble(4, k.getNilaiDisiplin());
            pstmt.setDouble(5, k.getNilaiInovasi());
            pstmt.setDouble(6, k.getNilaiAkhir());
            pstmt.setString(7, k.getStatus());
            pstmt.setInt(8, k.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("gagal mengubah data");
            e.printStackTrace();
        }
    }
    
    public void delete(int selectedId) {
        String query = "DELETE FROM evaluasi WHERE id = ?";
        try {
            PreparedStatement pstmt = connection.prepareStatement(query);
            pstmt.setInt(1, selectedId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("gagal menghapus data");
            e.printStackTrace();
        }
    }
    
}
