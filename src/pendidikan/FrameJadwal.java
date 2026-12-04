package pendidikan;

import javax.swing.*;

public class FrameJadwal extends FormDasar {

    private final JTextField tfId = readOnly("ID Jadwal (otomatis)");
    private final JTextField tfJam = tambah("Jam (mis. 08.30-10.00)", new JTextField());
    private final JComboBox<String> cbHari = combo("Hari", false,
            "Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu");
    private final JTextField tfKelas = tambah("Kelas", new JTextField());
    private final JComboBox<String> cbNip = combo("NIP Guru", false);
    private final JComboBox<String> cbNis = combo("NIS Siswa (boleh kosong)", false);
    private final JComboBox<String> cbMp = combo("Kode Mata Pelajaran", false);

    public FrameJadwal() {
        super("Data Jadwal");
        selesai(1050, 520);
    }

    @Override
    protected void simpan() {
        cek();
        db.simpanJadwal(ambil(tfJam), ambil(cbHari), ambil(tfKelas), ambil(cbNip),
                atauNull(ambil(cbNis)), ambil(cbMp));
    }

    @Override
    protected void ubah() {
        cek();
        wajib("ID Jadwal (pilih data di tabel)", ambil(tfId));
        db.ubahJadwal(angka("ID Jadwal", ambil(tfId)), ambil(tfJam), ambil(cbHari), ambil(tfKelas),
                ambil(cbNip), atauNull(ambil(cbNis)), ambil(cbMp));
    }

    @Override
    protected void hapus() {
        wajib("ID Jadwal (pilih data di tabel)", ambil(tfId));
        db.hapusJadwal(angka("ID Jadwal", ambil(tfId)));
    }

    private void cek() {
        wajib("Jam", ambil(tfJam));
        wajib("Kelas", ambil(tfKelas));
        wajib("NIP Guru", ambil(cbNip));
        wajib("Kode Mata Pelajaran", ambil(cbMp));
    }

    @Override
    protected void refresh() {
        isiCombo(cbNip, db.daftar("select nip from guru order by nip"), false);
        isiCombo(cbNis, db.daftar("select nis from siswa order by nis"), true);
        isiCombo(cbMp, db.daftar("select kd_mp from mata_pelajaran order by kd_mp"), false);
        tabel.setModel(db.tampil("select id_jadwal, jam, hari, kelas, nip, nis, kd_mp "
                + "from jadwal order by id_jadwal"));
    }
}
