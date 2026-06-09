package view;

import dao.ResepDAO;
import java.awt.*;
import javax.swing.*;
import model.Resep;

public class DetailResepFrame extends JFrame {

    public DetailResepFrame(
            Resep resep) {

        setTitle("Detail Resep");
        setSize(400,670);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);

        Color mint =
                new Color(
                        188,
                        241,
                        220);

        getContentPane().setBackground(mint);

        // ================= GAMBAR =================
        JLabel gambar =
                new JLabel();

        ImageIcon icon =
                new ImageIcon(
                        "images/"
                                + resep.getGambar());

        Image img =
                icon.getImage()
                        .getScaledInstance(
                                220,
                                140,
                                Image.SCALE_SMOOTH);

        gambar.setIcon(
                new ImageIcon(img));

        gambar.setBounds(
                80,
                30,
                220,
                140);

        add(gambar);

        // ================= NAMA =================
        JLabel nama =
                new JLabel(
                        resep.getNama());

        nama.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        24));

        nama.setBounds(
                40,
                185,
                320,
                35);

        add(nama);

        // ================= KATEGORI =================
        JLabel kategori =
                new JLabel(
                        "Kategori : "
                                + resep.getKategori());

        kategori.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        16));

        kategori.setBounds(
                40,
                225,
                200,
                25);

        add(kategori);

        // ================= RATING =================
        JLabel rating =
                new JLabel(
                        "★★★★★");

        rating.setForeground(
                new Color(
                        255,
                        185,
                        0));

        rating.setBounds(
                40,
                255,
                100,
                20);

        add(rating);

        // ================= DESKRIPSI =================
        JTextArea area =
                new JTextArea(
                        resep.getDeskripsi());

        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setEditable(false);

        JScrollPane scroll =
                new JScrollPane(
                        area);

        scroll.setBounds(
                40,
                290,
                300,
                200);

        add(scroll);

        // ================= BUTTON EDIT =================
        JButton edit =
                new JButton(
                        "Edit");

        edit.setBackground(
                new Color(
                        217,
                        132,
                        95));

        edit.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        16));

        edit.setBounds(
                30,
                530,
                100,
                40);

        edit.addActionListener(e -> {

            dispose();
            new EditResepFrame(
                    resep);
        });

        add(edit);

        // ================= BUTTON HAPUS =================
        JButton hapus =
                new JButton(
                        "Hapus");

        hapus.setBackground(
                new Color(
                        220,
                        80,
                        80));

        hapus.setForeground(
                Color.WHITE);

        hapus.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        16));

        hapus.setBounds(
                145,
                530,
                100,
                40);

        hapus.addActionListener(e -> {

            int confirm =
                    JOptionPane.showConfirmDialog(
                            null,
                            "Yakin ingin menghapus resep ini?",
                            "Konfirmasi",
                            JOptionPane.YES_NO_OPTION);

            if (confirm ==
                    JOptionPane.YES_OPTION) {

                ResepDAO dao =
                        new ResepDAO();

                boolean sukses =
                        dao.hapusResep(
                                resep.getId());

                if (sukses) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Resep berhasil dihapus!");

                    dispose();
                    new HomeFrame();

                } else {

                    JOptionPane.showMessageDialog(
                            null,
                            "Gagal menghapus resep!");
                }
            }
        });

        add(hapus);

        // ================= BUTTON KEMBALI =================
        JButton kembali =
                new JButton(
                        "Kembali");

        kembali.setBounds(
                260,
                530,
                100,
                40);

        kembali.addActionListener(e -> {

            dispose();
            new HomeFrame();
        });

        add(kembali);

        setVisible(true);
    }
}