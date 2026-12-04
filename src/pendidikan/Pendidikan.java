package pendidikan;

/**
 *
 * @author ACER
 */
public class Pendidikan {

    public static void main(String[] args) {
        crud db = new crud();

        // ---------- SIMPAN (urutan penting karena foreign key) ----------
        db.simpanMapel("120", "Bahasa Inggris");

        db.simpanGuru("2015020002", "Ahmad Fauzi", "1990-03-15", "Jakarta", "Laki-laki",
                "Mekar Jaya, Tangerang", "Islam", "081300000002", null, "Menikah", "Tetap",
                "STMIK Nusamandiri", "Sistem Informasi", 2014, "Guru Mapel");

        db.simpanSiswa("11150003", "Budi Santoso", "2002-05-10", "Tangerang", "Laki-laki",
                "Mekar Jaya, Tangerang", "081200000003", "Bapak Santoso", "X A");

        db.simpanJadwal("08.30-10.00", "Selasa", "X A", "2015020002", null, "120");

        db.simpanNilai("X A", 100, 90, 80, 85, "Ya", "11150003", "120", "2015020002");

        // ---------- UBAH ----------
        //db.ubahMapel("120", "English");
        //db.ubahJadwal(2, "10.00-11.30", "Rabu", "X A", "2015020002", null, "120");
        //db.ubahNilai(2, "X A", 100, 95, 85, 90, "Ya", "11150003", "120", "2015020002");

        // ---------- HAPUS (urutan kebalikan: nilai/jadwal dulu, baru guru/mapel) ----------
        //db.hapusNilai(2);
        //db.hapusJadwal(2);
        //db.hapusSiswa("11150003");
        //db.hapusGuru("2015020002");
        //db.hapusMapel("120");
    }
}