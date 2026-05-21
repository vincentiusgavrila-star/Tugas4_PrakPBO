/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import model.Movie;
import model.MovieDAO;
import java.util.List;
/**
 *
 * @author lenovo
 */
public class MovieController {
    private final MovieDAO movieDAO;

    public MovieController() {
        this.movieDAO = new MovieDAO();
    }

    //Create
    public String tambahMovie(String judul, String alurStr, String penokohanStr, String aktingStr) {

        if (judul == null || judul.trim().isEmpty()) {
            return "ERROR:Judul tidak boleh kosong!";
        }

        double alur, penokohan, akting;

        try {
            alur = Double.parseDouble(alurStr.trim());
            penokohan = Double.parseDouble(penokohanStr.trim());
            akting = Double.parseDouble(aktingStr.trim());

        } catch (NumberFormatException e) {
            return "ERROR:Nilai harus berupa angka!";
        }

        if (!isValidNilai(alur, penokohan, akting)) {
            return "ERROR:Nilai harus berada di antara 0 - 5!";
        }

        Movie movie = new Movie(judul.trim(), alur, penokohan, akting);

        boolean sukses = movieDAO.create(movie);

        return sukses
            ? "OK:Data movie berhasil ditambahkan"
            : "ERROR:Gagal menambahkan data";
    }

    //Read
    public List<Movie> getAllMovie() {
        return movieDAO.readAll();
    }

    public Movie getMovieByIndex(int index) {

        List<Movie> movies = getAllMovie();

        if (index < 0 || index >= movies.size()) {
            return null;
        }

        return movies.get(index);
    }

    //Update
    public String updateMovie(int id, String judul, String alurStr, String penokohanStr, String aktingStr) {

        if (id <= 0) {
            return "ERROR:Pilih data movie terlebih dahulu!";
        }

        if (judul == null || judul.trim().isEmpty()) {
            return "ERROR:Judul tidak boleh kosong!";
        }

        double alur, penokohan, akting;

        try {
            alur = Double.parseDouble(alurStr.trim());
            penokohan = Double.parseDouble(penokohanStr.trim());
            akting = Double.parseDouble(aktingStr.trim());
        } catch (NumberFormatException e) {
            return "ERROR:Nilai harus berupa angka!";
        }
        if (!isValidNilai(alur, penokohan, akting)) {
            return "ERROR:Nilai harus berada di antara 0 - 5!";
        }
        
        Movie movie = new Movie(id, judul.trim(), alur, penokohan, akting);

        boolean sukses = movieDAO.update(movie);

        return sukses
            ? "OK:Data movie berhasil diupdate"
            : "ERROR:Gagal update data";
    }

    //Delete
    public String deleteMovie(int id) {

        if (id <= 0) {
            return "ERROR:Pilih data terlebih dahulu!";
        }

        boolean sukses = movieDAO.delete(id);

        return sukses
            ? "OK:Data berhasil dihapus"
            : "ERROR:Gagal menghapus data";
    }

    //Validasi
    private boolean isValidNilai(double alur, double penokohan, double akting) {
        return alur >= 0 && alur <= 5 && penokohan >= 0 && penokohan <= 5 && akting >= 0 && akting <= 5;
    }
}
