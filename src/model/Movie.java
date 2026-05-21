/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author lenovo
 */
public class Movie implements IMOVIE{
    // Encapsulation: semua field private
    private int id;
    private String judul;
    private double alur;
    private double penokohan;
    private double akting;

    // Constructor default
    public Movie() {}

    // Constructor dengan parameter (tanpa id, untuk INSERT)
    public Movie(String judul, double alur, double penokohan, double akting) {
        this.judul = judul;
        this.alur = alur;
        this.penokohan = penokohan;
        this.akting = akting;
    }

    // Constructor lengkap (untuk READ dari database)
    public Movie(int id, String judul, double alur, double penokohan, double akting) {
        this.id = id;
        this.judul = judul;
        this.alur = alur;
        this.penokohan = penokohan;
        this.akting = akting;
    }

    // Implementasi Interface: Getter
    @Override
    public int getId() { return id; }

    @Override
    public String getJudul() { return judul; }

    @Override
    public double getAlur() { return alur; }

    @Override
    public double getPenokohan() { return penokohan; }

    @Override
    public double getAkting() { return akting; }

    //Nilai Rating
    @Override
    public double getNilai() {
        return (alur + penokohan + akting) / 3.0;
    }

    // Implementasi Interface: Setter
    @Override
    public void setId(int id) { this.id = id; }

    @Override
    public void setJudul(String judul) { this.judul = judul; }

    @Override
    public void setAlur(double alur) { this.alur = alur; }

    @Override
    public void setPenokohan(double penokohan) { this.penokohan = penokohan; }

    @Override
    public void setAkting(double akting) { this.akting = akting; }

    @Override
    public String toString() {
        return "Movie{id=" + id + ", judul=" + judul + ", alur=" + alur
                + ", penokohan=" + penokohan + ", akting=" + akting
                + ", nilai=" + getNilai() + "}";
    }
}
