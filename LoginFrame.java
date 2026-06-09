package view;

import dao.UserDAO;
import java.awt.*;
import javax.swing.*;
import model.User;
import utils.Session;

public class LoginFrame extends JFrame {

    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JLabel lblRegister;
    private JLabel lblImage;

    public LoginFrame() {

        setTitle("Login");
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

        // ================= GAMBAR =================
        ImageIcon icon =
                new ImageIcon(
                        "images/chef.png");

        Image img =
                icon.getImage()
                        .getScaledInstance(
                                180,
                                180,
                                Image.SCALE_SMOOTH);

        lblImage =
                new JLabel(
                        new ImageIcon(
                                img));

        lblImage.setBounds(
                105,
                90,
                180,
                180);

        add(lblImage);

        // ================= JUDUL =================
        JLabel title =
                new JLabel(
                        "Selamat Datang!");

        title.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        28));

        title.setBounds(
                80,
                270,
                300,
                40);

        add(title);

        // ================= EMAIL =================
        txtEmail =
                new JTextField();

        txtEmail.setBorder(
                BorderFactory.createTitledBorder(
                        "Email"));

        txtEmail.setBounds(
                70,
                350,
                250,
                50);

        add(txtEmail);

        // ================= PASSWORD =================
        txtPassword =
                new JPasswordField();

        txtPassword.setBorder(
                BorderFactory.createTitledBorder(
                        "Kata Sandi"));

        txtPassword.setBounds(
                70,
                430,
                250,
                50);

        add(txtPassword);

        // ================= LOGIN BUTTON =================
        btnLogin =
                new JButton(
                        "Masuk");

        btnLogin.setBounds(
                85,
                520,
                220,
                50);

        btnLogin.setBackground(
                new Color(
                        217,
                        132,
                        95));

        btnLogin.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        20));

        btnLogin.setFocusPainted(
                false);

        add(btnLogin);

        // ================= REGISTER =================
        lblRegister =
                new JLabel(
                        "Daftar Sekarang");

        lblRegister.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR));

        lblRegister.setBounds(
                120,
                590,
                180,
                30);

        lblRegister.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        20));

        add(lblRegister);

        lblRegister.addMouseListener(
                new java.awt.event.MouseAdapter() {

            @Override
            public void mouseClicked(
                    java.awt.event.MouseEvent evt) {

                dispose();
                new RegisterFrame();
            }
        });

        // ================= LOGIN DATABASE =================
        btnLogin.addActionListener(e -> {

            String email =
                    txtEmail.getText();

            String password =
                    String.valueOf(
                            txtPassword.getPassword());

            UserDAO dao =
                    new UserDAO();

            User user =
                    dao.loginUser(
                            email,
                            password);

            if (user != null) {

                // SIMPAN SESSION
                Session.setUser(
                        user);

                JOptionPane.showMessageDialog(
                        null,
                        "Login berhasil!");

                dispose();

                new HomeFrame();

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        "Email atau password salah!");
            }
        });

        setVisible(true);
    }
}