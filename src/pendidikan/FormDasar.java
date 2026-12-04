package pendidikan;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.text.JTextComponent;

/**
 * Kerangka dasar semua halaman CRUD: form di kiri, tabel di kanan,
 * tombol Simpan / Ubah / Hapus / Bersihkan / Refresh.
 * Urutan komponen form HARUS sama dengan urutan kolom pada SELECT di refresh().
 */
public abstract class FormDasar extends JFrame {

    protected final crud db = new crud();
    protected final JTable tabel = new JTable();
    private final JPanel form = new JPanel(new GridBagLayout());
    private final List<JComponent> komponen = new ArrayList<>();
    private int baris = 0;

    protected FormDasar(String judul) {
        super(judul);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));
        ((JComponent) getContentPane()).setBorder(new EmptyBorder(10, 10, 10, 10));

        JLabel lbJudul = new JLabel(judul, SwingConstants.CENTER);
        lbJudul.setFont(lbJudul.getFont().deriveFont(Font.BOLD, 20f));
        lbJudul.setBorder(new EmptyBorder(0, 0, 8, 0));
        add(lbJudul, BorderLayout.NORTH);

        form.setBorder(BorderFactory.createTitledBorder("Form Data"));
        JPanel pembungkus = new JPanel(new BorderLayout());
        pembungkus.add(form, BorderLayout.NORTH);
        JScrollPane spForm = new JScrollPane(pembungkus);
        spForm.setBorder(null);

        JButton btnSimpan = new JButton("Simpan");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnBersih = new JButton("Bersihkan");
        JButton btnRefresh = new JButton("Refresh");
        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 6));
        panelTombol.add(btnSimpan);
        panelTombol.add(btnUbah);
        panelTombol.add(btnHapus);
        panelTombol.add(btnBersih);
        panelTombol.add(btnRefresh);

        JPanel kiri = new JPanel(new BorderLayout());
        kiri.add(spForm, BorderLayout.CENTER);
        kiri.add(panelTombol, BorderLayout.SOUTH);

        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        tabel.setFillsViewportHeight(true);
        tabel.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabel.getSelectedRow() >= 0) {
                isiForm(tabel.getSelectedRow());
            }
        });

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, kiri, new JScrollPane(tabel));
        split.setResizeWeight(0.35);
        add(split, BorderLayout.CENTER);

        btnSimpan.addActionListener(e -> aksi(() -> { simpan(); refresh(); }));
        btnUbah.addActionListener(e -> aksi(() -> { ubah(); refresh(); }));
        btnHapus.addActionListener(e -> {
            if (JOptionPane.showConfirmDialog(this, "Yakin hapus data ini?", "Konfirmasi",
                    JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                aksi(() -> { hapus(); refresh(); bersih(); });
            }
        });
        btnBersih.addActionListener(e -> bersih());
        btnRefresh.addActionListener(e -> refresh());
    }

    /** Panggil di akhir constructor subclass. */
    protected void selesai(int lebar, int tinggi) {
        setSize(lebar, tinggi);
        setLocationRelativeTo(null);
        refresh();
    }

    // ---------- yang harus diisi subclass ----------
    protected abstract void simpan();
    protected abstract void ubah();
    protected abstract void hapus();
    protected abstract void refresh();

    // ---------- helper form ----------
    protected <T extends JComponent> T tambah(String label, T k) {
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 6, 4, 6);
        g.gridy = baris++;
        g.gridx = 0;
        g.anchor = GridBagConstraints.WEST;
        form.add(new JLabel(label), g);
        g.gridx = 1;
        g.weightx = 1;
        g.fill = GridBagConstraints.HORIZONTAL;
        if (k instanceof JTextField) {
            ((JTextField) k).setColumns(18);
        }
        form.add(k, g);
        komponen.add(k);
        return k;
    }

    protected JComboBox<String> combo(String label, boolean bisaDiketik, String... item) {
        JComboBox<String> cb = new JComboBox<>(item);
        cb.setEditable(bisaDiketik);
        return tambah(label, cb);
    }

    protected JTextField readOnly(String label) {
        JTextField tf = new JTextField();
        tf.setEditable(false);
        return tambah(label, tf);
    }

    protected void isiCombo(JComboBox<String> cb, List<String> data, boolean kosongBoleh) {
        Object lama = cb.getSelectedItem();
        cb.removeAllItems();
        if (kosongBoleh) {
            cb.addItem("");
        }
        for (String s : data) {
            cb.addItem(s);
        }
        if (lama != null) {
            cb.setSelectedItem(lama);
        }
    }

    protected String ambil(JComponent k) {
        Object v;
        if (k instanceof JTextComponent) {
            v = ((JTextComponent) k).getText();
        } else if (k instanceof JComboBox) {
            v = ((JComboBox<?>) k).getSelectedItem();
        } else {
            v = "";
        }
        return v == null ? "" : v.toString().trim();
    }

    protected String atauNull(String s) {
        return (s == null || s.trim().isEmpty()) ? null : s.trim();
    }

    protected void wajib(String namaField, String isi) {
        if (isi == null || isi.trim().isEmpty()) {
            throw new IllegalArgumentException(namaField + " wajib diisi");
        }
    }

    protected int angka(String namaField, String isi) {
        try {
            return Integer.parseInt(isi.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(namaField + " harus berupa angka bulat");
        }
    }

    protected double desimal(String namaField, String isi) {
        try {
            return Double.parseDouble(isi.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(namaField + " harus berupa angka");
        }
    }

    protected void bersih() {
        for (JComponent k : komponen) {
            if (k instanceof JTextComponent) {
                ((JTextComponent) k).setText("");
            } else if (k instanceof JComboBox && ((JComboBox<?>) k).getItemCount() > 0) {
                ((JComboBox<?>) k).setSelectedIndex(0);
            }
        }
        tabel.clearSelection();
    }

    /** Isi form dari baris tabel yang diklik (urutan kolom = urutan komponen). */
    protected void isiForm(int row) {
        for (int i = 0; i < komponen.size() && i < tabel.getColumnCount(); i++) {
            Object v = tabel.getValueAt(row, i);
            String teks = v == null ? "" : v.toString();
            JComponent k = komponen.get(i);
            if (k instanceof JTextComponent) {
                ((JTextComponent) k).setText(teks);
            } else if (k instanceof JComboBox) {
                ((JComboBox<?>) k).setSelectedItem(teks);
            }
        }
    }

    protected void pesan(String teks) {
        JOptionPane.showMessageDialog(this, teks);
    }

    private void aksi(Runnable r) {
        try {
            r.run();
        } catch (IllegalArgumentException e) {
            pesan(e.getMessage() == null ? "Format tanggal harus yyyy-MM-dd" : e.getMessage());
        } catch (Exception e) {
            pesan(String.valueOf(e.getMessage()));
        }
    }
}
