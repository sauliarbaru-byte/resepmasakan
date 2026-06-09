package view;

import dao.ResepDAO;
import model.Resep;

import java.awt.*;
import javax.swing.*;

public class EditResepFrame extends JFrame {

    private JTextField txtNama;
    private JComboBox<String> cbKategori;
    private JTextArea txtResep;
    private JTextField txtGambar;
    private JButton btnUpdate;

    public EditResepFrame(
            Resep resep) {

        setTitle("Edit Resep");
        setSize(400,650);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);

        Color mint =
                new Color(
                        188,
                        241,
                        220);

        getContentPane().setBackground(mint);

        // JUDUL
        JLabel title =
                new JLabel(
                        "Edit Resep");

        title.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        26));

        title.setBounds(
                110,
                25,
                220,
                35);

        add(title);

        // NAMA
        txtNama =
                new JTextField(
                        resep.getNama());

        txtNama.setBorder(
                BorderFactory.createTitledBorder(
                        "Nama Resep"));

        txtNama.setBounds(
                60,
                90,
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

        cbKategori.setSelectedItem(
                resep.getKategori());

        cbKategori.setBorder(
                BorderFactory.createTitledBorder(
                        "Kategori"));

        cbKategori.setBounds(
                60,
                160,
                260,
                55);

        add(cbKategori);

        // RESEP
        txtResep =
                new JTextArea(
                        resep.getDeskripsi());

        JScrollPane scroll =
                new JScrollPane(
                        txtResep);

        scroll.setBorder(
                BorderFactory.createTitledBorder(
                        "Resep"));

        scroll.setBounds(
                60,
                240,
                260,
                120);

        add(scroll);

        // GAMBAR
        txtGambar =
                new JTextField(
                        resep.getGambar());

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
        btnUpdate =
                new JButton(
                        "Update");

        btnUpdate.setBackground(
                new Color(
                        217,
                        132,
                        95));

        btnUpdate.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        18));

        btnUpdate.setBounds(
                105,
                500,
                170,
                45);

        add(btnUpdate);

        // ACTION UPDATE
        btnUpdate.addActionListener(e -> {

            resep.setNama(
                    txtNama.getText());

            resep.setKategori(
                    cbKategori.getSelectedItem()
                            .toString());

            resep.setDeskripsi(
                    txtResep.getText());

            resep.setGambar(
                    txtGambar.getText());

            ResepDAO dao =
                    new ResepDAO();

            boolean sukses =
                    dao.updateResep(
                            resep);

            if (sukses) {

                JOptionPane.showMessageDialog(
                        null,
                        "Resep berhasil diupdate!");

                dispose();
                new HomeFrame();

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        "Update gagal!");
            }
        });

        setVisible(true);
    }
}