package view;

import dao.ResepDAO;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import model.Resep;

public class HomeFrame extends JFrame {

    private JTextField txtSearch;
    private String kategoriAktif;

    // DEFAULT
    public HomeFrame() {
        this(null, "");
    }

    // FILTER
    public HomeFrame(
            String kategori) {

        this(
                kategori,
                "");
    }

    // FILTER + SEARCH
    public HomeFrame(
            String kategori,
            String keyword) {

        kategoriAktif =
                kategori;

        setTitle("Home");
        setSize(400,670);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);

        Color mint =
                new Color(
                        188,
                        241,
                        220);

        getContentPane().setBackground(
                mint);

        // ================= JUDUL =================
        JLabel hello =
                new JLabel(
                        "Hallo Chef Aulia!");

        hello.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        28));

        hello.setBounds(
                70,
                35,
                300,
                40);

        add(hello);

        // ================= BANNER =================
        ImageIcon bannerIcon =
                new ImageIcon(
                        "images/banner.png");

        Image bannerImg =
                bannerIcon.getImage()
                        .getScaledInstance(
                                230,
                                95,
                                Image.SCALE_SMOOTH);

        JLabel banner =
                new JLabel(
                        new ImageIcon(
                                bannerImg));

        banner.setBounds(
                85,
                100,
                230,
                95);

        add(banner);

        // ================= SEARCH =================
        txtSearch =
                new JTextField(
                        keyword);

        txtSearch.setBounds(
                75,
                205,
                240,
                35);

        txtSearch.setBorder(
                BorderFactory.createTitledBorder(
                        "Cari Resep"));

        add(txtSearch);

        txtSearch.addKeyListener(
                new KeyAdapter() {

            @Override
            public void keyReleased(
                    KeyEvent e) {

                dispose();

                new HomeFrame(
                        kategoriAktif,
                        txtSearch.getText());
            }
        });

        // ================= KATEGORI =================
        JLabel makanan =
                new JLabel(
                        "Makanan");

        makanan.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        18));

        makanan.setBounds(
                80,
                245,
                100,
                30);

        makanan.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR));

        makanan.addMouseListener(
                new MouseAdapter() {

            @Override
            public void mouseClicked(
                    MouseEvent e) {

                dispose();

                new HomeFrame(
                        "Makanan",
                        txtSearch.getText());
            }
        });

        add(makanan);

        JLabel minuman =
                new JLabel(
                        "Minuman");

        minuman.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        18));

        minuman.setBounds(
                230,
                245,
                100,
                30);

        minuman.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR));

        minuman.addMouseListener(
                new MouseAdapter() {

            @Override
            public void mouseClicked(
                    MouseEvent e) {

                dispose();

                new HomeFrame(
                        "Minuman",
                        txtSearch.getText());
            }
        });

        add(minuman);

        // ================= LOAD DATABASE =================
        ResepDAO dao =
                new ResepDAO();

        ArrayList<Resep> list;

        if (!keyword.isEmpty()) {

            ArrayList<Resep> hasil =
                    dao.searchResep(
                            keyword);

            if (kategori != null) {

                list =
                        new ArrayList<>();

                for (Resep r
                        : hasil) {

                    if (r.getKategori()
                            .equalsIgnoreCase(
                                    kategori)) {

                        list.add(r);
                    }
                }

            } else {

                list =
                        hasil;
            }

        } else if (kategori == null) {

            list =
                    dao.getAllResep();

        } else {

            list =
                    dao.getByKategori(
                            kategori);
        }

        int x = 55;
        int y = 285;

        for (int i = 0;
                i < list.size();
                i++) {

            Resep resep =
                    list.get(i);

            addCard(
                    x,
                    y,
                    resep);

            if (i % 2 == 0) {

                x = 215;

            } else {

                x = 55;
                y += 145;
            }

            if (y > 400) {
                break;
            }
        }

        // ================= NAVBAR =================
        JPanel nav =
                new JPanel();

        nav.setLayout(null);
        nav.setBackground(
                Color.WHITE);

        nav.setBounds(
                25,
                565,
                335,
                58);

        // HOME
        JLabel homeIcon =
                new JLabel(
                        "🏠",
                        SwingConstants.CENTER);

        homeIcon.setBounds(
                25,
                3,
                60,
                25);

        nav.add(homeIcon);

        JLabel homeTxt =
                new JLabel(
                        "Beranda",
                        SwingConstants.CENTER);

        homeTxt.setBounds(
                15,
                32,
                80,
                18);

        homeTxt.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR));

        homeTxt.addMouseListener(
                new MouseAdapter() {

            @Override
            public void mouseClicked(
                    MouseEvent e) {

                dispose();
                new HomeFrame();
            }
        });

        nav.add(homeTxt);

        // ================= TOMBOL + =================
        JButton tambah =
                new JButton(
                        "+");

        tambah.setBackground(
                new Color(
                        217,
                        132,
                        95));

        tambah.setForeground(
                Color.BLACK);

        tambah.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        28));

        tambah.setFocusPainted(
                false);

        tambah.setMargin(
                new Insets(
                        0,
                        0,
                        0,
                        0));

        tambah.setBounds(
                138,
                0,
                60,
                45);

        tambah.addActionListener(e -> {

            dispose();
            new TambahResepFrame();
        });

        nav.add(tambah);

        JLabel tambahTxt =
                new JLabel(
                        "Tambah",
                        SwingConstants.CENTER);

        tambahTxt.setBounds(
                120,
                40,
                90,
                15);

        nav.add(tambahTxt);

        // ================= PROFIL =================
        JPanel panelProfil =
                new JPanel();

        panelProfil.setLayout(
                null);

        panelProfil.setOpaque(
                false);

        panelProfil.setBounds(
                240,
                0,
                80,
                55);

        panelProfil.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR));

        panelProfil.addMouseListener(
                new MouseAdapter() {

            @Override
            public void mouseClicked(
                    MouseEvent e) {

                dispose();
                new ProfilFrame();
            }
        });

        JLabel profile =
                new JLabel(
                        "👤",
                        SwingConstants.CENTER);

        profile.setBounds(
                10,
                0,
                60,
                25);

        panelProfil.add(
                profile);

        JLabel profileTxt =
                new JLabel(
                        "Profil",
                        SwingConstants.CENTER);

        profileTxt.setBounds(
                0,
                28,
                80,
                20);

        panelProfil.add(
                profileTxt);

        nav.add(
                panelProfil);

        // NAV WAJIB DITAMBAHKAN
        add(
                nav);

        setVisible(
                true);
    }

    // ================= CARD =================
    private void addCard(
            int x,
            int y,
            Resep resep) {

        JPanel card =
                new JPanel();

        card.setLayout(
                null);

        card.setBackground(
                Color.WHITE);

        card.setBounds(
                x,
                y,
                130,
                125);

        JLabel gambar =
                new JLabel();

        ImageIcon icon =
                new ImageIcon(
                        "images/"
                                + resep.getGambar());

        Image img =
                icon.getImage()
                        .getScaledInstance(
                                110,
                                60,
                                Image.SCALE_SMOOTH);

        gambar.setIcon(
                new ImageIcon(
                        img));

        gambar.setBounds(
                10,
                10,
                110,
                60);

        JLabel nama =
                new JLabel(
                        "<html>"
                                + resep.getNama()
                                + "</html>");

        nama.setBounds(
                10,
                75,
                110,
                30);

        nama.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        12));

        String bintang =
                "";

        for (int i = 0;
                i < resep.getRating();
                i++) {

            bintang += "★";
        }

        JLabel star =
                new JLabel(
                        bintang);

        star.setForeground(
                new Color(
                        255,
                        185,
                        0));

        star.setBounds(
                10,
                103,
                80,
                20);

        card.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR));

        card.addMouseListener(
                new MouseAdapter() {

            @Override
            public void mouseClicked(
                    MouseEvent e) {

                dispose();

                new DetailResepFrame(
                        resep);
            }
        });

        card.add(gambar);
        card.add(nama);
        card.add(star);

        add(card);
    }
}