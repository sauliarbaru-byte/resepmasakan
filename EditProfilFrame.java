package view;

import dao.UserDAO;
import java.awt.*;
import javax.swing.*;
import model.User;
import utils.Session;

public class EditProfilFrame extends JFrame {

    public EditProfilFrame() {

        User user =
                Session.getUser();

        setTitle("Edit Profil");
        setSize(400,550);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);

        getContentPane().setBackground(
                new Color(
                        188,
                        241,
                        220));

        JLabel title =
                new JLabel(
                        "Edit Profil");

        title.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        28));

        title.setBounds(
                105,
                30,
                200,
                40);

        add(title);

        JTextField txtNama =
                new JTextField(
                        user.getNama());

        txtNama.setBorder(
                BorderFactory.createTitledBorder(
                        "Nama"));

        txtNama.setBounds(
                60,
                110,
                250,
                50);

        add(txtNama);

        JTextField txtHp =
                new JTextField(
                        user.getNoHp());

        txtHp.setBorder(
                BorderFactory.createTitledBorder(
                        "No HP"));

        txtHp.setBounds(
                60,
                190,
                250,
                50);

        add(txtHp);

        JTextArea txtAlamat =
                new JTextArea(
                        user.getAlamat());

        JScrollPane scroll =
                new JScrollPane(
                        txtAlamat);

        scroll.setBorder(
                BorderFactory.createTitledBorder(
                        "Alamat"));

        scroll.setBounds(
                60,
                270,
                250,
                90);

        add(scroll);

        JButton simpan =
                new JButton(
                        "Simpan");

        simpan.setBounds(
                70,
                400,
                110,
                45);

        simpan.addActionListener(e -> {

            user.setNama(
                    txtNama.getText());

            user.setNoHp(
                    txtHp.getText());

            user.setAlamat(
                    txtAlamat.getText());

            UserDAO dao =
                    new UserDAO();

            boolean sukses =
                    dao.updateProfil(
                            user);

            if (sukses) {

                Session.setUser(
                        user);

                JOptionPane.showMessageDialog(
                        null,
                        "Profil berhasil diperbarui!");

                dispose();
                new ProfilFrame();

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        "Gagal update profil!");
            }
        });

        add(simpan);

        JButton kembali =
                new JButton(
                        "Kembali");

        kembali.setBounds(
                200,
                400,
                110,
                45);

        kembali.addActionListener(e -> {

            dispose();
            new ProfilFrame();
        });

        add(kembali);

        setVisible(true);
    }
}