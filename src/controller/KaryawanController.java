/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.table.DefaultTableModel;
import view.ViewKaryawan;
import model.KaryawanDAO;
import model.Karyawan;
import java.util.*;
import javax.swing.JOptionPane;

/**
 *
 * @author Lab Informatika
 */
public class KaryawanController {
    private ViewKaryawan view;
    private KaryawanDAO dao;
    private int selectedId = -1;
    
    public KaryawanController(ViewKaryawan view, KaryawanDAO dao) {
        this.view = view;
        this.dao= dao;
        
        loadTableData();
        this.view.getBtnAdd().addActionListener(e -> insertData());
        this.view.getBtnUpdate().addActionListener(e -> updateData());
        this.view.getBtnDelete().addActionListener(e -> deleteData());
        this.view.getBtnClear().addActionListener(e -> clear());
        
        this.view.getTable().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = view.getTable().getSelectedRow();
                if (row != -1) {
                    selectedId = Integer.parseInt(view.getTable().getValueAt(row, 0).toString());
                }
                view.tfId.setText(view.getTable().getValueAt(row, 0).toString());
                view.tfNama.setText(view.getTable().getValueAt(row, 1).toString());
                view.cbDivisi.setSelectedItem(view.getTable().getValueAt(row, 2).toString());
                view.tfTarget.setText(view.getTable().getValueAt(row, 3).toString());
                view.tfDisiplin.setText(view.getTable().getValueAt(row, 4).toString());
                view.tfInovasi.setText(view.getTable().getValueAt(row, 5).toString());
            }
        });
        
    }
    
    private void loadTableData() {
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);
        List<Karyawan> karyawans = dao.index();
        for (Karyawan k : karyawans) {
            Object[] rowData = {
                k.getId(),
                k.getNama(),
                k.getDivisi(),
                k.getNilaiTarget(),
                k.getNilaiDisiplin(),
                k.getNilaiInovasi(),
                k.getNilaiAkhir(),
                k.getStatus()
            };
            model.addRow(rowData);
        }
    }
    
    private void insertData() {
        try {
            String nama = view.getTfNama().getText();
            String divisi = view.getCbDivisi().getSelectedItem().toString();
            Double target = Double.parseDouble(view.getTfTarget().getText());
            Double disiplin = Double.parseDouble(view.getTfDisiplin().getText());
            Double inovasi = Double.parseDouble(view.getTfInovasi().getText());
            
            double nilaiAkhir = 
                (50.0/100) * target
                + (30.0/100) * disiplin
                + (20.0/100) * inovasi;
            
            String status = "TETAP";
            if (divisi.equals("Divisi Teknis")) {
                if (nilaiAkhir >= 80.0) {
                    status = "PROMOSI";
                }
            } else {
                if (nilaiAkhir >= 85.0) {
                    status = "PROMOSI";
                }
            }
            
            Karyawan karyawan = new Karyawan(0, nama, divisi, target, disiplin, inovasi, nilaiAkhir, status);
            dao.create(karyawan);
            JOptionPane.showMessageDialog(view, "Berhasil menambahkan data");
            loadTableData();
        } catch (Exception e) {
            System.out.println("gagal menambah data [CONTROLLLER]");
            e.printStackTrace();
        }
    }
    
    private void updateData() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(view, "Pilih baris dahulu");
            return;
        }
        
        try {
            String nama = view.getTfNama().getText();
            String divisi = view.getCbDivisi().getSelectedItem().toString();
            Double target = Double.parseDouble(view.getTfTarget().getText());
            Double disiplin = Double.parseDouble(view.getTfDisiplin().getText());
            Double inovasi = Double.parseDouble(view.getTfInovasi().getText());
            
            double nilaiAkhir = 
                (50.0/100) * target
                + (30.0/100) * disiplin
                + (20.0/100) * inovasi;
            
            String status = "TETAP";
            if (divisi.equals("Divisi Teknis")) {
                if (nilaiAkhir >= 80.0) {
                    status = "PROMOSI";
                }
            } else {
                if (nilaiAkhir >= 85.0) {
                    status = "PROMOSI";
                }
            }
            
            Karyawan karyawan = new Karyawan(selectedId, nama, divisi, target, disiplin, inovasi, nilaiAkhir, status);
            dao.update(karyawan);
            JOptionPane.showMessageDialog(view, "Berhasil mengubah data");
            loadTableData();
        } catch (Exception e) {
            System.out.println("gagal menambah data [CONTROLLLER]");
            e.printStackTrace();
        }
    }
    
    private void deleteData() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(view, "Pilih baris dahulu");
            return;
        }
        
        try {
            dao.delete(selectedId);
            JOptionPane.showMessageDialog(view, "Berhasil mengubah data");
            loadTableData();
        } catch (Exception e) {
            System.out.println("gagal menambah data [CONTROLLLER]");
            e.printStackTrace();
        }
    }
    
    private void clear() {
        this.view.getTfNama().setText("");
        this.view.getTfTarget().setText("");
        this.view.getTfDisiplin().setText("");
        this.view.getTfInovasi().setText("");
    }
}
