/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ilham
 */
public abstract class Tiket {
    
    protected String kodeTiket;
    protected Jadwal jadwal;
    protected double hargaDasar;

    // Constructor
    public Tiket(String kodeTiket, Jadwal jadwal, double hargaDasar) throws DataTiketInvalidException {

        if (!kodeTiket.startsWith("TIX")) {
            throw new DataTiketInvalidException("Kode tiket harus diawali TIX");
        }

        if (hargaDasar <= 0) {
            throw new DataTiketInvalidException("Harga dasar harus lebih dari 0");
        }

        this.kodeTiket = kodeTiket;
        this.jadwal = jadwal;
        this.hargaDasar = hargaDasar;
    }

    // Getter
    public String getKodeTiket() {
        return kodeTiket;
    }

    public String getJadwal() {
        return jadwal.getDetailJadwal();
    }

    // Method abstract
    public abstract double hitungHarga();
}
