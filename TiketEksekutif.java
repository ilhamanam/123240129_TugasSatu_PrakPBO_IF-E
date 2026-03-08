/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ilham
 */
public class TiketEksekutif extends Tiket implements LayananEksklusif {

    public TiketEksekutif(String kodeTiket, Jadwal jadwal, double hargaDasar)
            throws DataTiketInvalidException {

        super(kodeTiket, jadwal, hargaDasar);
    }

    @Override
    public double hitungHarga() {
        return hargaDasar + 50000;
    }

    @Override
    public String getFasilitasTambahan() {
        return "Makan Siang";
    }
}
