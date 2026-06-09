package dao;

import database.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.Resep;

public class ResepDAO {

    private Connection conn;

    public ResepDAO() {
        conn = Koneksi.getConnection();
    }

    // ================= TAMBAH RESEP =================
    public boolean tambahResep(
            Resep resep) {

        String sql =
                "INSERT INTO resep(nama,kategori,resep,gambar,rating) VALUES(?,?,?,?,?)";

        try {

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(
                    1,
                    resep.getNama());

            ps.setString(
                    2,
                    resep.getKategori());

            ps.setString(
                    3,
                    resep.getDeskripsi());

            ps.setString(
                    4,
                    resep.getGambar());

            ps.setInt(
                    5,
                    resep.getRating());

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            System.out.println(
                    "Tambah resep gagal : "
                            + e.getMessage());

            return false;
        }
    }

    // ================= AMBIL SEMUA =================
    public ArrayList<Resep> getAllResep() {

        ArrayList<Resep> list =
                new ArrayList<>();

        String sql =
                "SELECT * FROM resep";

        try {

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                Resep resep =
                        new Resep();

                resep.setId(
                        rs.getInt("id"));

                resep.setNama(
                        rs.getString("nama"));

                resep.setKategori(
                        rs.getString("kategori"));

                resep.setDeskripsi(
                        rs.getString("resep"));

                resep.setGambar(
                        rs.getString("gambar"));

                resep.setRating(
                        rs.getInt("rating"));

                list.add(resep);
            }

        } catch (Exception e) {

            System.out.println(
                    "Load gagal : "
                            + e.getMessage());
        }

        return list;
    }

    // ================= FILTER =================
    public ArrayList<Resep> getByKategori(
            String kategori) {

        ArrayList<Resep> list =
                new ArrayList<>();

        String sql =
                "SELECT * FROM resep WHERE kategori=?";

        try {

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(
                    1,
                    kategori);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                Resep resep =
                        new Resep();

                resep.setId(
                        rs.getInt("id"));

                resep.setNama(
                        rs.getString("nama"));

                resep.setKategori(
                        rs.getString("kategori"));

                resep.setDeskripsi(
                        rs.getString("resep"));

                resep.setGambar(
                        rs.getString("gambar"));

                resep.setRating(
                        rs.getInt("rating"));

                list.add(resep);
            }

        } catch (Exception e) {

            System.out.println(
                    "Filter gagal : "
                            + e.getMessage());
        }

        return list;
    }

    // ================= SEARCH =================
    public ArrayList<Resep> searchResep(
            String keyword) {

        ArrayList<Resep> list =
                new ArrayList<>();

        String sql =
                "SELECT * FROM resep WHERE nama LIKE ?";

        try {

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(
                    1,
                    "%"
                            + keyword
                            + "%");

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                Resep resep =
                        new Resep();

                resep.setId(
                        rs.getInt("id"));

                resep.setNama(
                        rs.getString("nama"));

                resep.setKategori(
                        rs.getString("kategori"));

                resep.setDeskripsi(
                        rs.getString("resep"));

                resep.setGambar(
                        rs.getString("gambar"));

                resep.setRating(
                        rs.getInt("rating"));

                list.add(resep);
            }

        } catch (Exception e) {

            System.out.println(
                    "Search gagal : "
                            + e.getMessage());
        }

        return list;
    }

    // ================= UPDATE =================
    public boolean updateResep(
            Resep resep) {

        String sql =
                "UPDATE resep SET nama=?, kategori=?, resep=?, gambar=?, rating=? WHERE id=?";

        try {

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(
                    1,
                    resep.getNama());

            ps.setString(
                    2,
                    resep.getKategori());

            ps.setString(
                    3,
                    resep.getDeskripsi());

            ps.setString(
                    4,
                    resep.getGambar());

            ps.setInt(
                    5,
                    resep.getRating());

            ps.setInt(
                    6,
                    resep.getId());

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            System.out.println(
                    "Update gagal : "
                            + e.getMessage());

            return false;
        }
    }

    // ================= HAPUS =================
    public boolean hapusResep(
            int id) {

        String sql =
                "DELETE FROM resep WHERE id=?";

        try {

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(
                    1,
                    id);

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            System.out.println(
                    "Hapus gagal : "
                            + e.getMessage());

            return false;
        }
    }
}