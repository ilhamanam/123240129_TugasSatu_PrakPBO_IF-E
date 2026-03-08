/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ilham
 */
public class Jadwal {
     private String tanggal;
    private String waktu;
    private String stasiunTujuan;

    // Constructor
    public Jadwal(String tanggal, String waktu, String stasiunTujuan) {
        this.tanggal = tanggal;
        this.waktu = waktu;
        this.stasiunTujuan = stasiunTujuan;
    }

    // Method untuk mendapatkan detail jadwal
    public String getDetailJadwal() {
        return tanggal + " " + waktu + " - Tujuan: " + stasiunTujuan;
    }

    // Getter
    public String getTanggal() {
        return tanggal;
    }

    public String getWaktu() {
        return waktu;
    }

    public String getStasiunTujuan() {
        return stasiunTujuan;
    }
}
