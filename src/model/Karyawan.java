/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Lab Informatika
 */
public class Karyawan {
    private int id;
    private String nama;
    private String divisi;
    private double nilaiTarget;
    private double nilaiDisiplin;
    private double nilaiInovasi;
    private double nilaiAkhir;
    private String status;
    
    public Karyawan() {}
         
    public Karyawan(
        int id,
        String nama,
        String divisi,
        double nilaiTarget,
        double nilaiDisiplin,
        double nilaiInovasi,
        double nilaiAkhir,
        String status
    ) {
        this.id = id;
        this.nama = nama;
        this.divisi = divisi;
        this.nilaiTarget = nilaiTarget;
        this.nilaiDisiplin = nilaiDisiplin;
        this.nilaiInovasi = nilaiInovasi;
        this.nilaiAkhir = nilaiAkhir;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getDivisi() {
        return divisi;
    }

    public void setDivisi(String divisi) {
        this.divisi = divisi;
    }

    public double getNilaiTarget() {
        return nilaiTarget;
    }

    public void setNilaiTarget(double nilaiTarget) {
        this.nilaiTarget = nilaiTarget;
    }

    public double getNilaiDisiplin() {
        return nilaiDisiplin;
    }

    public void setNilaiDisiplin(double nilaiDisiplin) {
        this.nilaiDisiplin = nilaiDisiplin;
    }

    public double getNilaiInovasi() {
        return nilaiInovasi;
    }

    public void setNilaiInovasi(double nilaiInovasi) {
        this.nilaiInovasi = nilaiInovasi;
    }

    public double getNilaiAkhir() {
        return nilaiAkhir;
    }

    public void setNilaiAkhir(double nilaiAkhir) {
        this.nilaiAkhir = nilaiAkhir;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    
    
}
