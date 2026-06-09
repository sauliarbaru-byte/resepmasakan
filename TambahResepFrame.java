package view;

import dao.ResepDAO;
import java.awt.*;
import javax.swing.*;
import model.Resep;

public class TambahResepFrame extends JFrame {

    private JTextField txtNama;
    private JComboBox<String> cbKategori;
    private JTextArea txtResep;
    private JTextField txtGambar;
    private JButton btnSimpan;

    public TambahResepFrame() {

        setTitle("Tambah Resep");
        setSize(400,650);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);

        Color mint =
                new Color(188,241,220);

        getContentPane().setBackground(mint);

        // JUDUL
        JLabel title =
                new JLabel("Tambah Resep");

        title.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        26));

        title.setBounds(
                95,
                30,
                250,
                40);

        add(title);

        // NAMA
        txtNama =
                new JTextField();

        txtNama.setBorder(
                BorderFactory.createTitledBorder(
                        "Nama Resep"));

        txtNama.setBounds(
                60,
                100,
                260,
                50);

        add(txtNama);

        // KATEGORI
        cbKategori =
                new JComboBox<>();

        cbKategori.addItem(
                "Makanan");

        cbKategori.addItem(
                "Minuman");

        cbKategori.setBorder(
                BorderFactory.createTitledBorder(
                        "Kategori"));

        cbKategori.setBounds(
                60,
                170,
                260,
                55);

        add(cbKategori);

        // RESEP
        txtResep =
                new JTextArea();

        txtResep.setBorder(
                BorderFactory.createTitledBorder(
                        "Resep"));

        JScrollPane scroll =
                new JScrollPane(
                        txtResep);
        
        scroll.setBounds(
                60,
                250,
                260,
                120);

        add(scroll);

        // GAMBAR
        txtGambar =
                new JTextField();

        txtGambar.setBorder(
                BorderFactory.createTitledBorder(
                        "Nama File Gambar"));

        txtGambar.setBounds(
                60,
                390,
                260,
                50);

        add(txtGambar);

        // BUTTON
        btnSimpan =
                new JButton(
                        "Simpan");

        btnSimpan.setBackground(
                new Color(
                        217,132,95));

        btnSimpan.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        18));

        btnSimpan.setBounds(
                100,
                500,
                180,
                50);

        add(btnSimpan);

        // ACTION
        btnSimpan.addActionListener(e -> {

                Resep resep =
                new Resep();

        resep.setNama(
                txtNama.getText());

        resep.setKategori(
                cbKategori.getSelectedItem()
                        .toString());

        resep.setDeskripsi(
        txtResep.getText());

        resep.setGambar(
                txtGambar.getText());

        resep.setRating(5);

            ResepDAO dao =
                    new ResepDAO();

            boolean sukses =
                    dao.tambahResep(
                            resep);

            if (sukses) {

                JOptionPane.showMessageDialog(
                        null,
                        "Resep berhasil ditambah!");

                dispose();
                new HomeFrame();

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        "Gagal tambah resep!");
            }
        });

        setVisible(true);
    }
}