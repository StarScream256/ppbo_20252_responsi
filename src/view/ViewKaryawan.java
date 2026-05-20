//tambahin controller dan actionListener
package view;

import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.DefaultTableModel;

public class ViewKaryawan extends JFrame {
    public JTable table;
    public DefaultTableModel tableModel;
    public JTextField tfId, tfNama, tfTarget, tfDisiplin, tfInovasi;
    public JComboBox<String> cbDivisi;
    public JButton btnAdd, btnUpdate, btnDelete, btnClear;

    public ViewKaryawan() {
        setTitle("Sistem Evaluasi Kinerja Karyawan");
        setSize(850, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        
        String[] cols = {"ID", "Nama", "Divisi", "Target", "Disiplin", "Inovasi", "Nilai Akhir", "Status"};
        tableModel = new DefaultTableModel(cols, 0);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 20, 550, 350);
        add(scrollPane);

        JLabel lNama = new JLabel("Nama Karyawan:");
        lNama.setBounds(600, 20, 150, 20);
        add(lNama);
        tfNama = new JTextField();
        tfNama.setBounds(600, 40, 200, 25);
        add(tfNama);

        JLabel lDivisi = new JLabel("Divisi:");
        lDivisi.setBounds(600, 70, 150, 20);
        add(lDivisi);
        cbDivisi = new JComboBox<>(new String[]{"Divisi Teknis", "Divisi Pemasaran"});
        cbDivisi.setBounds(600, 90, 200, 25);
        add(cbDivisi);

        JLabel lTarget = new JLabel("Nilai Target:");
        lTarget.setBounds(600, 120, 150, 20);
        add(lTarget);
        tfTarget = new JTextField();
        tfTarget.setBounds(600, 140, 200, 25);
        add(tfTarget);

        JLabel lDisiplin = new JLabel("Nilai Kedisiplinan:");
        lDisiplin.setBounds(600, 170, 150, 20);
        add(lDisiplin);
        tfDisiplin = new JTextField();
        tfDisiplin.setBounds(600, 190, 200, 25);
        add(tfDisiplin);

        JLabel lInovasi = new JLabel("Nilai Inovasi:");
        lInovasi.setBounds(600, 220, 150, 20);
        add(lInovasi);
        tfInovasi = new JTextField();
        tfInovasi.setBounds(600, 240, 200, 25);
        add(tfInovasi);

        btnAdd = new JButton("Add");
        btnAdd.setBounds(600, 280, 90, 25);
        add(btnAdd);

        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(710, 280, 90, 25);
        add(btnUpdate);

        btnDelete = new JButton("Delete");
        btnDelete.setBounds(600, 315, 90, 25);
        add(btnDelete);

        btnClear = new JButton("Clear");
        btnClear.setBounds(710, 315, 90, 25);
        add(btnClear);

        tfId = new JTextField(); // Hidden Field

        setVisible(true);
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    public void setTableModel(DefaultTableModel tableModel) {
        this.tableModel = tableModel;
    }

    public JTable getTable() {
        return table;
    }

    public void setTable(JTable table) {
        this.table = table;
    }

    public JTextField getTfId() {
        return tfId;
    }

    public void setTfId(JTextField tfId) {
        this.tfId = tfId;
    }

    public JTextField getTfNama() {
        return tfNama;
    }

    public void setTfNama(JTextField tfNama) {
        this.tfNama = tfNama;
    }

    public JTextField getTfTarget() {
        return tfTarget;
    }

    public void setTfTarget(JTextField tfTarget) {
        this.tfTarget = tfTarget;
    }

    public JTextField getTfDisiplin() {
        return tfDisiplin;
    }

    public void setTfDisiplin(JTextField tfDisiplin) {
        this.tfDisiplin = tfDisiplin;
    }

    public JTextField getTfInovasi() {
        return tfInovasi;
    }

    public void setTfInovasi(JTextField tfInovasi) {
        this.tfInovasi = tfInovasi;
    }

    public JComboBox<String> getCbDivisi() {
        return cbDivisi;
    }

    public void setCbDivisi(JComboBox<String> cbDivisi) {
        this.cbDivisi = cbDivisi;
    }

    public JButton getBtnAdd() {
        return btnAdd;
    }

    public void setBtnAdd(JButton btnAdd) {
        this.btnAdd = btnAdd;
    }

    public JButton getBtnUpdate() {
        return btnUpdate;
    }

    public void setBtnUpdate(JButton btnUpdate) {
        this.btnUpdate = btnUpdate;
    }

    public JButton getBtnDelete() {
        return btnDelete;
    }

    public void setBtnDelete(JButton btnDelete) {
        this.btnDelete = btnDelete;
    }

    public JButton getBtnClear() {
        return btnClear;
    }

    public void setBtnClear(JButton btnClear) {
        this.btnClear = btnClear;
    }
}