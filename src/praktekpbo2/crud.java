package pendidikan;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * CRUD untuk database pendidikan_2410010146
 * Tabel: guru, mata_pelajaran, siswa, jadwal, nilai
 *
 * @author ACER
 */
public class crud {
    private String username = "root";
    private String password = "";
    private String urlDatabase = "jdbc:mysql://localhost:3306/pendidikan_2410010146";
    private Connection koneksidb;

    public crud() {
        try {
            // Connector/J 5.x (sesuai mysql-connector-java-5.1.23). Kalau pakai 8.x: com.mysql.cj.jdbc.Driver
            Driver driverku = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksidb = DriverManager.getConnection(urlDatabase, username, password);
            System.out.println("database terkoneksi");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // Helper: jalankan insert/update/delete dengan parameter
    private void eksekusi(String sql, String pesanSukses, Object... param) {
        try {
            PreparedStatement perintah = this.koneksidb.prepareStatement(sql);
            for (int i = 0; i < param.length; i++) {
                perintah.setObject(i + 1, param[i]);
            }
            int hasil = perintah.executeUpdate();
            if (hasil > 0) {
                JOptionPane.showMessageDialog(null, pesanSukses);
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // Helper: ubah String "yyyy-MM-dd" jadi java.sql.Date (null tetap null)
    private java.sql.Date tgl(String tanggal) {
        return (tanggal == null || tanggal.isEmpty()) ? null : java.sql.Date.valueOf(tanggal);
    }

    // ===================== MATA PELAJARAN =====================
    public void simpanMapel(String kdMp, String nmMp) {
        eksekusi("insert into mata_pelajaran (kd_mp, nm_mp) values (?, ?)",
                "data mata pelajaran berhasil disimpan", kdMp, nmMp);
    }

    public void ubahMapel(String kdMp, String nmMp) {
        eksekusi("update mata_pelajaran set nm_mp = ? where kd_mp = ?",
                "data mata pelajaran berhasil diubah", nmMp, kdMp);
    }

    public void hapusMapel(String kdMp) {
        eksekusi("delete from mata_pelajaran where kd_mp = ?",
                "data mata pelajaran berhasil dihapus", kdMp);
    }

    // ===================== GURU =====================
    // tglLahir: yyyy-MM-dd | jnsKelamin: "Laki-laki" / "Perempuan" | thnLulus: contoh 2015
    public void simpanGuru(String nip, String nmGuru, String tglLahir, String tmptLahir,
                           String jnsKelamin, String alamat, String agama, String noTlp,
                           String fotoGuru, String statusPribadi, String statusJabatan,
                           String nmPt, String jurusan, int thnLulus, String jabatan) {
        eksekusi("insert into guru (nip, nm_guru, tgl_lahir, tmpt_lahir, jns_kelamin, alamat, "
                + "agama, no_tlp, foto_guru, status_pribadi, status_jabatan, nm_pt, jurusan, "
                + "thn_lulus, jabatan) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)",
                "data guru berhasil disimpan",
                nip, nmGuru, tgl(tglLahir), tmptLahir, jnsKelamin, alamat, agama, noTlp,
                fotoGuru, statusPribadi, statusJabatan, nmPt, jurusan, thnLulus, jabatan);
    }

    public void ubahGuru(String nip, String nmGuru, String tglLahir, String tmptLahir,
                         String jnsKelamin, String alamat, String agama, String noTlp,
                         String fotoGuru, String statusPribadi, String statusJabatan,
                         String nmPt, String jurusan, int thnLulus, String jabatan) {
        eksekusi("update guru set nm_guru=?, tgl_lahir=?, tmpt_lahir=?, jns_kelamin=?, alamat=?, "
                + "agama=?, no_tlp=?, foto_guru=?, status_pribadi=?, status_jabatan=?, nm_pt=?, "
                + "jurusan=?, thn_lulus=?, jabatan=? where nip=?",
                "data guru berhasil diubah",
                nmGuru, tgl(tglLahir), tmptLahir, jnsKelamin, alamat, agama, noTlp,
                fotoGuru, statusPribadi, statusJabatan, nmPt, jurusan, thnLulus, jabatan, nip);
    }

    public void hapusGuru(String nip) {
        eksekusi("delete from guru where nip = ?", "data guru berhasil dihapus", nip);
    }

    // ===================== SISWA =====================
    public void simpanSiswa(String nis, String nmSiswa, String tglLahir, String tmptLahir,
                            String jnsKelamin, String alamat, String noTlp,
                            String nmOrangtua, String kelas) {
        eksekusi("insert into siswa (nis, nm_siswa, tgl_lahir, tmpt_lahir, jns_kelamin, alamat, "
                + "no_tlp, nm_orangtua, kelas) values (?, ?, ?, ?, ?, ?, ?, ?, ?)",
                "data siswa berhasil disimpan",
                nis, nmSiswa, tgl(tglLahir), tmptLahir, jnsKelamin, alamat, noTlp, nmOrangtua, kelas);
    }

    public void ubahSiswa(String nis, String nmSiswa, String tglLahir, String tmptLahir,
                          String jnsKelamin, String alamat, String noTlp,
                          String nmOrangtua, String kelas) {
        eksekusi("update siswa set nm_siswa=?, tgl_lahir=?, tmpt_lahir=?, jns_kelamin=?, alamat=?, "
                + "no_tlp=?, nm_orangtua=?, kelas=? where nis=?",
                "data siswa berhasil diubah",
                nmSiswa, tgl(tglLahir), tmptLahir, jnsKelamin, alamat, noTlp, nmOrangtua, kelas, nis);
    }

    public void hapusSiswa(String nis) {
        eksekusi("delete from siswa where nis = ?", "data siswa berhasil dihapus", nis);
    }

    // ===================== JADWAL =====================
    // id_jadwal auto increment, jadi tidak diisi saat simpan
    // hari: Senin/Selasa/Rabu/Kamis/Jumat/Sabtu | nis boleh null
    public void simpanJadwal(String jam, String hari, String kelas, String nip, String nis, String kdMp) {
        eksekusi("insert into jadwal (jam, hari, kelas, nip, nis, kd_mp) values (?, ?, ?, ?, ?, ?)",
                "data jadwal berhasil disimpan", jam, hari, kelas, nip, nis, kdMp);
    }

    public void ubahJadwal(int idJadwal, String jam, String hari, String kelas,
                           String nip, String nis, String kdMp) {
        eksekusi("update jadwal set jam=?, hari=?, kelas=?, nip=?, nis=?, kd_mp=? where id_jadwal=?",
                "data jadwal berhasil diubah", jam, hari, kelas, nip, nis, kdMp, idJadwal);
    }

    public void hapusJadwal(int idJadwal) {
        eksekusi("delete from jadwal where id_jadwal = ?", "data jadwal berhasil dihapus", idJadwal);
    }

    // ===================== NILAI =====================
    // id_nilai auto increment | tampil: "Ya" / "Tidak"
    // nilai_rata dihitung otomatis dari rata-rata absen, tugas, uts, uas
    private double rata(double absen, double tugas, double uts, double uas) {
        return (absen + tugas + uts + uas) / 4.0;
    }

    public void simpanNilai(String kelas, double absen, double tugas, double uts, double uas,
                            String tampil, String nis, String kdMp, String nip) {
        eksekusi("insert into nilai (kelas, nilai_absen, nilai_tugas, nilai_uts, nilai_uas, "
                + "nilai_rata, tampil, nis, kd_mp, nip) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)",
                "data nilai berhasil disimpan",
                kelas, absen, tugas, uts, uas, rata(absen, tugas, uts, uas), tampil, nis, kdMp, nip);
    }

    public void ubahNilai(int idNilai, String kelas, double absen, double tugas, double uts,
                          double uas, String tampil, String nis, String kdMp, String nip) {
        eksekusi("update nilai set kelas=?, nilai_absen=?, nilai_tugas=?, nilai_uts=?, nilai_uas=?, "
                + "nilai_rata=?, tampil=?, nis=?, kd_mp=?, nip=? where id_nilai=?",
                "data nilai berhasil diubah",
                kelas, absen, tugas, uts, uas, rata(absen, tugas, uts, uas),
                tampil, nis, kdMp, nip, idNilai);
    }

    public void hapusNilai(int idNilai) {
        eksekusi("delete from nilai where id_nilai = ?", "data nilai berhasil dihapus", idNilai);
    }

    // ===================== TAMPIL DATA (untuk GUI) =====================
    // Menjalankan SELECT dan mengembalikan model tabel untuk JTable
    public DefaultTableModel tampil(String sql) {
        DefaultTableModel model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        try (Statement st = this.koneksidb.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            ResultSetMetaData md = rs.getMetaData();
            int n = md.getColumnCount();
            for (int i = 1; i <= n; i++) {
                model.addColumn(md.getColumnLabel(i));
            }
            while (rs.next()) {
                Object[] baris = new Object[n];
                for (int i = 0; i < n; i++) {
                    baris[i] = rs.getObject(i + 1);
                }
                model.addRow(baris);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return model;
    }

    // Mengambil daftar nilai kolom pertama (untuk isi ComboBox foreign key)
    public List<String> daftar(String sql) {
        List<String> hasil = new ArrayList<>();
        try (Statement st = this.koneksidb.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                hasil.add(rs.getString(1));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return hasil;
    }
}
