/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author lenovo
 */
public class MovieDAO extends BaseDAO implements ICRUD<Movie> {
    //Create
    @Override
    public boolean create(Movie movie) {
        String sql = "INSERT INTO movie (judul, alur, penokohan, akting, nilai) VALUES (?, ?, ?, ?, ?)";
        try {
            Connection conn = getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, movie.getJudul());
            pstmt.setDouble(2, movie.getAlur());
            pstmt.setDouble(3, movie.getPenokohan());
            pstmt.setDouble(4, movie.getAkting());
            pstmt.setDouble(5, movie.getNilai());
            int rows = pstmt.executeUpdate();
            pstmt.close();
            return rows > 0;
        } catch (SQLException e) {
            System.err.println("Error CREATE movie: " + e.getMessage());
            return false;
        }
    }

    //Read
    @Override
    public List<Movie> readAll() {
        List<Movie> list = new ArrayList<>();
        String sql = "SELECT * FROM movie ORDER BY id ASC";
        try {
            Connection conn = getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Movie m = new Movie(
                        rs.getInt("id"),
                        rs.getString("judul"),
                        rs.getDouble("alur"),
                        rs.getDouble("penokohan"),
                        rs.getDouble("akting")
                );
                list.add(m);
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.err.println("Error READ movie: " + e.getMessage());
        }
        return list;
    }

    //Update
    @Override
    public boolean update(Movie movie) {
        String sql = "UPDATE movie SET judul=?, alur=?, penokohan=?, akting=?, nilai=? WHERE id=?";
        try {
            Connection conn = getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, movie.getJudul());
            pstmt.setDouble(2, movie.getAlur());
            pstmt.setDouble(3, movie.getPenokohan());
            pstmt.setDouble(4, movie.getAkting());
            pstmt.setDouble(5, movie.getNilai());
            pstmt.setInt(6, movie.getId());
            int rows = pstmt.executeUpdate();
            pstmt.close();
            return rows > 0;
        } catch (SQLException e) {
            System.err.println("Error UPDATE movie: " + e.getMessage());
            return false;
        }
    }

    //Delete
    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM movie WHERE id=?";
        try {
            Connection conn = getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            pstmt.close();
            return rows > 0;
        } catch (SQLException e) {
            System.err.println("Error DELETE movie: " + e.getMessage());
            return false;
        }
    }
}
