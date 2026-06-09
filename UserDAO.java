package dao;

import database.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import model.User;

public class UserDAO {

    private Connection conn;

    public UserDAO() {

        conn =
                Koneksi.getConnection();
    }

    // ================= REGISTER =================
    public boolean registerUser(
            User user) {

        String sql =
                "INSERT INTO user(nama,email,password,no_hp,alamat) VALUES(?,?,?,?,?)";

        try {

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(
                    1,
                    user.getNama());

            ps.setString(
                    2,
                    user.getEmail());

            ps.setString(
                    3,
                    user.getPassword());

            ps.setString(
                    4,
                    user.getNoHp());

            ps.setString(
                    5,
                    user.getAlamat());

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            System.out.println(
                    "Register gagal : "
                            + e.getMessage());

            return false;
        }
    }

    // ================= LOGIN =================
    public User loginUser(
            String email,
            String password) {

        String sql =
                "SELECT * FROM user WHERE email=? AND password=?";

        try {

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(
                    1,
                    email);

            ps.setString(
                    2,
                    password);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                User user =
                        new User();

                user.setId(
                        rs.getInt("id"));

                user.setNama(
                        rs.getString("nama"));

                user.setEmail(
                        rs.getString("email"));

                user.setPassword(
                        rs.getString("password"));

                user.setNoHp(
                        rs.getString("no_hp"));

                user.setAlamat(
                        rs.getString("alamat"));

                return user;
            }

        } catch (Exception e) {

            System.out.println(
                    "Login gagal : "
                            + e.getMessage());
        }

        return null;
    }

    // ================= UPDATE PROFIL =================
    public boolean updateProfil(
            User user) {

        String sql =
                "UPDATE user SET nama=?, no_hp=?, alamat=? WHERE id=?";

        try {

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(
                    1,
                    user.getNama());

            ps.setString(
                    2,
                    user.getNoHp());

            ps.setString(
                    3,
                    user.getAlamat());

            ps.setInt(
                    4,
                    user.getId());

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            System.out.println(
                    "Update profil gagal : "
                            + e.getMessage());

            return false;
        }
    }
}