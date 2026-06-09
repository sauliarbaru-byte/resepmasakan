package view;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import model.User;
import utils.Session;

public class ProfilFrame extends JFrame {

    public ProfilFrame() {

        User user =
                Session.getUser();

        setTitle("Profil");
        setSize(400,670);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);

        // ================= COLOR =================
        Color mint =
                new Color(
                        188,
                        241,
                        220);

        Color card =
                Color.WHITE;

        Color softGreen =
                new Color(
                        236,
                        248,
                        243);

        Color accent =
                new Color(
                        217,
                        132,
                        95);

        Color dark =
                new Color(
                        60,
                        60,
                        60);

        getContentPane().setBackground(
                mint);

        // ================= TITLE =================
        JLabel title =
                new JLabel(
                        "Profil",
                        SwingConstants.CENTER);

        title.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        34));

        title.setForeground(
                dark);

        title.setBounds(
                100,
                35,
                180,
                40);

        add(title);

        // ================= SUBTITLE =================
        JLabel subtitle =
                new JLabel(
                        "Kelola akun kamu",
                        SwingConstants.CENTER);

        subtitle.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        14));

        subtitle.setForeground(
                new Color(
                        95,
                        95,
                        95));

        subtitle.setBounds(
                90,
                78,
                200,
                20);

        add(subtitle);

        // ================= MAIN CARD =================
        JPanel mainCard =
                new JPanel();

        mainCard.setLayout(
                null);

        mainCard.setBackground(
                card);

        mainCard.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(
                                new Color(
                                        225,
                                        235,
                                        230),
                                2,
                                true),
                        new EmptyBorder(
                                15,
                                15,
                                15,
                                15)));

        mainCard.setBounds(
                35,
                125,
                315,
                340);

        add(mainCard);

        // ================= NAMA =================
        JPanel namaBox =
                createInfoBox(
                        "Nama",
                        user.getNama(),
                        softGreen);

        namaBox.setBounds(
                20,
                25,
                275,
                75);

        mainCard.add(
                namaBox);

        // ================= HP =================
        JPanel hpBox =
                createInfoBox(
                        "No HP",
                        user.getNoHp(),
                        softGreen);

        hpBox.setBounds(
                20,
                120,
                275,
                75);

        mainCard.add(
                hpBox);

        // ================= ALAMAT =================
        JPanel alamatBox =
                new JPanel();

        alamatBox.setLayout(
                null);

        alamatBox.setBackground(
                softGreen);

        alamatBox.setBorder(
                new LineBorder(
                        new Color(
                                205,
                                220,
                                214),
                        1,
                        true));

        alamatBox.setBounds(
                20,
                215,
                275,
                95);

        JLabel alamatTitle =
                new JLabel(
                        "Alamat");

        alamatTitle.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        14));

        alamatTitle.setBounds(
                15,
                10,
                100,
                20);

        alamatBox.add(
                alamatTitle);

        JTextArea alamat =
                new JTextArea(
                        user.getAlamat());

        alamat.setEditable(
                false);

        alamat.setFocusable(
                false);

        alamat.setLineWrap(
                true);

        alamat.setWrapStyleWord(
                true);

        alamat.setBackground(
                Color.WHITE);

        alamat.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        15));

        JScrollPane scroll =
                new JScrollPane(
                        alamat);

        scroll.setBounds(
                15,
                35,
                245,
                45);

        scroll.setBorder(
                BorderFactory.createLineBorder(
                        Color.WHITE,
                        1,
                        true));

        alamatBox.add(
                scroll);

        mainCard.add(
                alamatBox);

        // ================= EDIT BUTTON =================
        JButton edit =
                new JButton(
                        "Edit Profil");

        edit.setBackground(
                accent);

        edit.setForeground(
                Color.WHITE);

        edit.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        15));

        edit.setFocusPainted(
                false);

        edit.setBorder(
                BorderFactory.createEmptyBorder());

        edit.setBounds(
                55,
                510,
                125,
                45);

        edit.addActionListener(e -> {

            dispose();
            new EditProfilFrame();
        });

        add(edit);

        // ================= BACK BUTTON =================
        JButton kembali =
                new JButton(
                        "Kembali");

        kembali.setBackground(
                new Color(
                        95,
                        110,
                        120));

        kembali.setForeground(
                Color.WHITE);

        kembali.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        15));

        kembali.setFocusPainted(
                false);

        kembali.setBorder(
                BorderFactory.createEmptyBorder());

        kembali.setBounds(
                205,
                510,
                125,
                45);

        kembali.addActionListener(e -> {

            dispose();
            new HomeFrame();
        });

        add(kembali);

        setVisible(true);
    }

    // ================= BOX BUILDER =================
    private JPanel createInfoBox(
            String title,
            String value,
            Color bg) {

        JPanel panel =
                new JPanel();

        panel.setLayout(
                null);

        panel.setBackground(
                bg);

        panel.setBorder(
                new LineBorder(
                        new Color(
                                205,
                                220,
                                214),
                        1,
                        true));

        JLabel lblTitle =
                new JLabel(
                        title);

        lblTitle.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        14));

        lblTitle.setBounds(
                15,
                8,
                100,
                20);

        panel.add(lblTitle);

        JPanel whiteBox =
                new JPanel();

        whiteBox.setBackground(
                Color.WHITE);

        whiteBox.setBounds(
                15,
                33,
                245,
                28);

        whiteBox.setLayout(
                new FlowLayout(
                        FlowLayout.LEFT,
                        10,
                        4));

        JLabel valueLbl =
                new JLabel(
                        value);

        valueLbl.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        15));

        whiteBox.add(
                valueLbl);

        panel.add(
                whiteBox);

        return panel;
    }
}