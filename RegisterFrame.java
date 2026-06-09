package view;

import dao.UserDAO;
import model.User;

import javax.swing.*;
import java.awt.*;

public class RegisterFrame extends JFrame {

    private JTextField txtNama;
    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JButton btnDaftar;

    public RegisterFrame() {

        setTitle("Register");
        setSize(400, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);

        Color mint =
                new Color(188,241,220);

        getContentPane().setBackground(mint);

        // Judul
        JLabel title =
                new JLabel("Buat Akun Baru");

        title.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        28));

        title.setBounds(
                70,
                170,
                300,
                40);

        add(title);

        // Nama
        txtNama =
                new JTextField();

        txtNama.setBorder(
                BorderFactory.createTitledBorder(
                        "Nama Lengkap"));

        txtNama.setBounds(
                70,
                260,
                250,
                50);

        add(txtNama);

        // Email
        txtEmail =
                new JTextField();

        txtEmail.setBorder(
                BorderFactory.createTitledBorder(
                        "Email"));

        txtEmail.setBounds(
                70,
                340,
                250,
                50);

        add(txtEmail);

        // Password
        txtPassword =
                new JPasswordField();

        txtPassword.setBorder(
                BorderFactory.createTitledBorder(
                        "Kata Sandi"));

        txtPassword.setBounds(
                70,
                420,
                250,
                50);

        add(txtPassword);

        // Button
        btnDaftar =
                new JButton("Daftar");

        btnDaftar.setBounds(
                85,
                520,
                220,
                50);

        btnDaftar.setBackground(
                new Color(217,132,95));

        btnDaftar.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        20));

        btnDaftar.setFocusPainted(false);

        add(btnDaftar);

        // Action register
        btnDaftar.addActionListener(e -> {

            User user =
                    new User();

            user.setNama(
                    txtNama.getText());

            user.setEmail(
                    txtEmail.getText());

            user.setPassword(
                    String.valueOf(
                            txtPassword.getPassword()));

            UserDAO dao =
                    new UserDAO();

            boolean sukses =
                    dao.registerUser(user);

            if (sukses) {

                JOptionPane.showMessageDialog(
                        null,
                        "Registrasi berhasil!");

                dispose();
                new LoginFrame();

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        "Registrasi gagal!");
            }
        });

        setVisible(true);
    }
}