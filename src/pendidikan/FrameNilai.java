/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package pendidikan;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author lawak
 */
public class FrameNilai extends javax.swing.JFrame {

    /**
     * Creates new form FrameNilai
     */
    private DefaultTableModel model;

public FrameNilai() {
    initComponents();
    setLocationRelativeTo(null);
    txtId.setEditable(false);
    txtRata.setEditable(false);
    model = new DefaultTableModel(new String[]{"ID", "NIS", "Nama Siswa", "Kd MP",
        "NIP", "Kelas", "Absen", "Tugas", "UTS", "UAS", "Rata-rata"}, 0);
    tblNilai.setModel(model);
    isiCombo();
    tampilData();

    tblNilai.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent e) {
            isiForm();
        }
    });
}

private Connection koneksi() throws SQLException {
    return DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/pendidikan_2410010146", "root", "");
}

// isi combo dari tabel: kolom 1 = kode, kolom 2 = nama
private void isiCombo(JComboBox<String> cb, Connection c, String sql) throws SQLException {
    cb.removeAllItems();
    try (PreparedStatement ps = c.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
            cb.addItem(rs.getString(1) + " - " + rs.getString(2));
        }
    }
}

private void isiCombo() {
    try (Connection c = koneksi()) {
        isiCombo(cbSiswa, c, "select nis, nm_siswa from siswa");
        isiCombo(cbMapel, c, "select * from mata_pelajaran");
        isiCombo(cbGuru, c, "select * from guru");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }
}

// ambil kode (bagian sebelum " - ") dari item yang dipilih
private String kodeDipilih(JComboBox<String> cb) {
    Object item = cb.getSelectedItem();
    if (item == null) {
        return "";
    }
    String s = item.toString();
    int i = s.indexOf(" - ");
    return i < 0 ? s : s.substring(0, i);
}

private void pilihCombo(JComboBox<String> cb, String kode) {
    for (int i = 0; i < cb.getItemCount(); i++) {
        if (cb.getItemAt(i).startsWith(kode + " - ")) {
            cb.setSelectedIndex(i);
            return;
        }
    }
}

private void tampilData() {
    model.setRowCount(0);
    String sql = "select n.id_nilai, n.nis, s.nm_siswa, n.kd_mp, n.nip, n.kelas, "
            + "n.nilai_absen, n.nilai_tugas, n.nilai_uts, n.nilai_uas, n.nilai_rata "
            + "from nilai n left join siswa s on n.nis = s.nis order by n.id_nilai";
    try (Connection c = koneksi();
         PreparedStatement ps = c.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
            Object[] baris = new Object[11];
            for (int i = 0; i < 11; i++) {
                baris[i] = rs.getObject(i + 1);
            }
            model.addRow(baris);
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Gagal tampil data: " + e.getMessage());
    }
}

private void isiForm() {
    int b = tblNilai.getSelectedRow();
    if (b < 0) {
        return;
    }
    txtId.setText(String.valueOf(model.getValueAt(b, 0)));
    pilihCombo(cbSiswa, String.valueOf(model.getValueAt(b, 1)));
    pilihCombo(cbMapel, String.valueOf(model.getValueAt(b, 3)));
    pilihCombo(cbGuru, String.valueOf(model.getValueAt(b, 4)));
    jLabel1.setText(String.valueOf(model.getValueAt(b, 5)));
    txtAbsen.setText(String.valueOf(model.getValueAt(b, 6)));
    txtTugas.setText(String.valueOf(model.getValueAt(b, 7)));
    txtUts.setText(String.valueOf(model.getValueAt(b, 8)));
    txtUas.setText(String.valueOf(model.getValueAt(b, 9)));
    txtRata.setText(String.valueOf(model.getValueAt(b, 10)));
}

private void bersih() {
    txtId.setText("");
    jLabel1.setText("");
    txtAbsen.setText("");
    txtTugas.setText("");
    txtUts.setText("");
    txtUas.setText("");
    txtRata.setText("");
    if (cbSiswa.getItemCount() > 0) cbSiswa.setSelectedIndex(0);
    if (cbMapel.getItemCount() > 0) cbMapel.setSelectedIndex(0);
    if (cbGuru.getItemCount() > 0) cbGuru.setSelectedIndex(0);
    tblNilai.clearSelection();
    jLabel1.requestFocus();
}

// baca 4 nilai, cek angka 0-100, kembalikan {absen, tugas, uts, uas, rata}
private double[] bacaNilai() {
    try {
        double a = Double.parseDouble(txtAbsen.getText().trim());
        double t = Double.parseDouble(txtTugas.getText().trim());
        double u = Double.parseDouble(txtUts.getText().trim());
        double s = Double.parseDouble(txtUas.getText().trim());
        double[] semua = {a, t, u, s};
        for (double x : semua) {
            if (x < 0 || x > 100) {
                JOptionPane.showMessageDialog(this, "Semua nilai harus antara 0 sampai 100!");
                return null;
            }
        }
        double rata = Math.round((a + t + u + s) / 4 * 100) / 100.0;
        txtRata.setText(String.valueOf(rata));
        return new double[]{a, t, u, s, rata};
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Semua nilai harus berupa angka!");
        return null;
    }
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        cbSiswa = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        cbMapel = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        txtAbsen = new javax.swing.JTextField();
        btnTambah = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnTutup = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblNilai = new javax.swing.JTable();
        txtKelas = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtTugas = new javax.swing.JTextField();
        txtUts = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtUas = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtRata = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        cbGuru = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        btnBatal = new javax.swing.JButton();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(jTable2);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Id Nilai");

        jLabel2.setText("Siswa");

        cbSiswa.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel3.setText(" Mata Pelajaran");

        cbMapel.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel4.setText(" Nilai Absen");

        txtAbsen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtAbsenActionPerformed(evt);
            }
        });

        btnTambah.setText("Tambah");
        btnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahActionPerformed(evt);
            }
        });

        btnUbah.setText("Ubah");
        btnUbah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUbahActionPerformed(evt);
            }
        });

        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnTutup.setText("Tutup");
        btnTutup.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTutupActionPerformed(evt);
            }
        });

        tblNilai.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane3.setViewportView(tblNilai);

        jLabel5.setText("Kelas");

        jLabel6.setText("Tugas");

        jLabel7.setText("Uts");

        jLabel8.setText("Uas");

        txtRata.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtRataActionPerformed(evt);
            }
        });

        jLabel9.setText("Rata rata");

        cbGuru.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel10.setText("Guru");

        btnBatal.setText("Batal");
        btnBatal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBatalActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane3)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(99, 99, 99)
                                        .addComponent(cbGuru, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(231, 231, 231)
                                        .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(btnTambah, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addGap(18, 18, 18)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(btnUbah)
                                                .addGap(18, 18, 18)
                                                .addComponent(btnHapus)
                                                .addGap(31, 31, 31)
                                                .addComponent(btnTutup)
                                                .addGap(18, 18, 18)
                                                .addComponent(btnBatal))
                                            .addGroup(layout.createSequentialGroup()
                                                .addGap(24, 24, 24)
                                                .addComponent(txtAbsen, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtRata, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 208, Short.MAX_VALUE)))
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cbMapel, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 49, Short.MAX_VALUE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cbSiswa, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(jLabel8, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 49, Short.MAX_VALUE)
                                .addComponent(jLabel7, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtTugas, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtKelas, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtUts, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtUas, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(44, 44, 44))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(7, 7, 7)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9)
                            .addComponent(cbGuru, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel10))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtKelas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(cbSiswa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6)
                            .addComponent(txtTugas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel3)
                                    .addComponent(cbMapel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(25, 25, 25)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtUts, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel7))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtUas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel8))
                        .addGap(7, 7, 7)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(txtAbsen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(txtRata, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTambah)
                    .addComponent(btnUbah)
                    .addComponent(btnHapus)
                    .addComponent(btnTutup)
                    .addComponent(btnBatal))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(169, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtRataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtRataActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtRataActionPerformed

    private void txtAbsenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtAbsenActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtAbsenActionPerformed

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
        if (cbSiswa.getSelectedItem() == null || cbMapel.getSelectedItem() == null
        || cbGuru.getSelectedItem() == null) {
    JOptionPane.showMessageDialog(this, "Pilih siswa, mata pelajaran, dan guru!");
    return;
}
double[] n = bacaNilai();
if (n == null) {
    return;
}
String sql = "insert into nilai (kelas, nilai_absen, nilai_tugas, nilai_uts, nilai_uas, "
        + "nilai_rata, tampil, nis, kd_mp, nip) values (?, ?, ?, ?, ?, ?, 'Ya', ?, ?, ?)";
try (Connection c = koneksi(); PreparedStatement ps = c.prepareStatement(sql)) {
    ps.setString(1, txtKelas.getText().trim());
    ps.setDouble(2, n[0]);
    ps.setDouble(3, n[1]);
    ps.setDouble(4, n[2]);
    ps.setDouble(5, n[3]);
    ps.setDouble(6, n[4]);
    ps.setString(7, kodeDipilih(cbSiswa));
    ps.setString(8, kodeDipilih(cbMapel));
    ps.setString(9, kodeDipilih(cbGuru));
    ps.executeUpdate();
    JOptionPane.showMessageDialog(this, "Data berhasil ditambahkan");
    tampilData();
    bersih();
} catch (SQLException e) {
    JOptionPane.showMessageDialog(this, e.getMessage());
}
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        if (txtId.getText().trim().isEmpty()) {
    JOptionPane.showMessageDialog(this, "Pilih dulu data di tabel!");
    return;
}
double[] n = bacaNilai();
if (n == null) {
    return;
}
String sql = "update nilai set kelas=?, nilai_absen=?, nilai_tugas=?, nilai_uts=?, "
        + "nilai_uas=?, nilai_rata=?, nis=?, kd_mp=?, nip=? where id_nilai=?";
try (Connection c = koneksi(); PreparedStatement ps = c.prepareStatement(sql)) {
    ps.setString(1, txtKelas.getText().trim());
    ps.setDouble(2, n[0]);
    ps.setDouble(3, n[1]);
    ps.setDouble(4, n[2]);
    ps.setDouble(5, n[3]);
    ps.setDouble(6, n[4]);
    ps.setString(7, kodeDipilih(cbSiswa));
    ps.setString(8, kodeDipilih(cbMapel));
    ps.setString(9, kodeDipilih(cbGuru));
    ps.setString(10, txtId.getText().trim());
    ps.executeUpdate();
    JOptionPane.showMessageDialog(this, "Data berhasil diubah");
    tampilData();
    bersih();
} catch (SQLException e) {
    JOptionPane.showMessageDialog(this, e.getMessage());
}
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        if (txtId.getText().trim().isEmpty()) {
    JOptionPane.showMessageDialog(this, "Pilih dulu data di tabel!");
    return;
}
int pilih = JOptionPane.showConfirmDialog(this, "Yakin hapus data ini?",
        "Konfirmasi", JOptionPane.YES_NO_OPTION);
if (pilih != JOptionPane.YES_OPTION) {
    return;
}
try (Connection c = koneksi();
     PreparedStatement ps = c.prepareStatement("delete from nilai where id_nilai=?")) {
    ps.setString(1, txtId.getText().trim());
    ps.executeUpdate();
    JOptionPane.showMessageDialog(this, "Data berhasil dihapus");
    tampilData();
    bersih();
} catch (SQLException e) {
    JOptionPane.showMessageDialog(this, e.getMessage());
}
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatalActionPerformed
        bersih();
    }//GEN-LAST:event_btnBatalActionPerformed

    private void btnTutupActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTutupActionPerformed
        dispose();
    }//GEN-LAST:event_btnTutupActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FrameNilai.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrameNilai.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrameNilai.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrameNilai.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrameNilai().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBatal;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnTambah;
    private javax.swing.JButton btnTutup;
    private javax.swing.JButton btnUbah;
    private javax.swing.JComboBox<String> cbGuru;
    private javax.swing.JComboBox<String> cbMapel;
    private javax.swing.JComboBox<String> cbSiswa;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTable tblNilai;
    private javax.swing.JTextField txtAbsen;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtKelas;
    private javax.swing.JTextField txtRata;
    private javax.swing.JTextField txtTugas;
    private javax.swing.JTextField txtUas;
    private javax.swing.JTextField txtUts;
    // End of variables declaration//GEN-END:variables
}
