package pendidikan;

import java.io.File;
import javax.swing.*;

public class FrameGuru extends FormDasar {

    private final JTextField tfNip = tambah("NIP", new JTextField());
    private final JTextField tfNama = tambah("Nama Guru", new JTextField());
    private final JTextField tfTgl = tambah("Tgl Lahir (yyyy-MM-dd)", new JTextField());
    private final JTextField tfTmpt = tambah("Tempat Lahir", new JTextField());
    private final JComboBox<String> cbJk = combo("Jenis Kelamin", false, "Laki-laki", "Perempuan");
    private final JTextField tfAlamat = tambah("Alamat", new JTextField());
    private final JComboBox<String> cbAgama = combo("Agama", true,
            "Islam", "Kristen", "Katolik", "Hindu", "Buddha", "Konghucu");
    private final JTextField tfTlp = tambah("No. Telepon", new JTextField());
    private final JTextField tfFoto = tambah("Foto Guru (path)", new JTextField());
    private final JComboBox<String> cbStatusPribadi = combo("Status Pribadi", true,
            "Menikah", "Belum Menikah");
    private final JComboBox<String> cbStatusJabatan = combo("Status Jabatan", true,
            "Tetap", "Honorer");
    private final JTextField tfPt = tambah("Nama Perguruan Tinggi", new JTextField());
    private final JTextField tfJurusan = tambah("Jurusan", new JTextField());
    private final JTextField tfThn = tambah("Tahun Lulus", new JTextField());
    private final JTextField tfJabatan = tambah("Jabatan", new JTextField());

    public FrameGuru() {
        super("Data Guru");
        JButton pilih = new JButton("Pilih foto...");
        pilih.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                File f = fc.getSelectedFile();
                tfFoto.setText(f.getAbsolutePath());
            }
        });
        tambah("", pilih);
        selesai(1250, 620);
    }

    @Override
    protected void simpan() {
        cek();
        db.simpanGuru(ambil(tfNip), ambil(tfNama), atauNull(ambil(tfTgl)), ambil(tfTmpt),
                ambil(cbJk), ambil(tfAlamat), ambil(cbAgama), ambil(tfTlp),
                atauNull(ambil(tfFoto)), ambil(cbStatusPribadi), ambil(cbStatusJabatan),
                ambil(tfPt), ambil(tfJurusan), angka("Tahun Lulus", ambil(tfThn)), ambil(tfJabatan));
    }

    @Override
    protected void ubah() {
        cek();
        db.ubahGuru(ambil(tfNip), ambil(tfNama), atauNull(ambil(tfTgl)), ambil(tfTmpt),
                ambil(cbJk), ambil(tfAlamat), ambil(cbAgama), ambil(tfTlp),
                atauNull(ambil(tfFoto)), ambil(cbStatusPribadi), ambil(cbStatusJabatan),
                ambil(tfPt), ambil(tfJurusan), angka("Tahun Lulus", ambil(tfThn)), ambil(tfJabatan));
    }

    @Override
    protected void hapus() {
        wajib("NIP", ambil(tfNip));
        db.hapusGuru(ambil(tfNip));
    }

    private void cek() {
        wajib("NIP", ambil(tfNip));
        wajib("Nama Guru", ambil(tfNama));
    }

    @Override
    protected void refresh() {
        tabel.setModel(db.tampil("select nip, nm_guru, tgl_lahir, tmpt_lahir, jns_kelamin, alamat, "
                + "agama, no_tlp, foto_guru, status_pribadi, status_jabatan, nm_pt, jurusan, "
                + "thn_lulus, jabatan from guru order by nip"));
    }
}
