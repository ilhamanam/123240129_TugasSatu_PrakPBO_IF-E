/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ilham
 */

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayList<Tiket> daftarTiket = new ArrayList<>();

        String lanjut = "y";

        while (lanjut.equalsIgnoreCase("y") && daftarTiket.size() < 100) {

            try {

                System.out.print("Kode Booking (Awali TIX): ");
                String kode = input.nextLine();

                System.out.print("Tanggal: ");
                String tanggal = input.nextLine();

                System.out.print("Waktu: ");
                String waktu = input.nextLine();

                System.out.print("Stasiun Tujuan: ");
                String tujuan = input.nextLine();

                System.out.print("Harga Dasar: ");
                double harga = Double.parseDouble(input.nextLine());

                System.out.print("Kelas (1=Ekonomi, 2=Eksekutif, 3=Luxury): ");
                int kelas = Integer.parseInt(input.nextLine());

                Jadwal jadwal = new Jadwal(tanggal, waktu, tujuan);

                Tiket tiket;

                if (kelas == 1) {
                    tiket = new TiketEkonomi(kode, jadwal, harga);
                } 
                else if (kelas == 2) {
                    tiket = new TiketEksekutif(kode, jadwal, harga);
                } 
                else {
                    tiket = new TiketLuxury(kode, jadwal, harga);
                }

                daftarTiket.add(tiket);

                System.out.println("[INFO] Tiket berhasil diterbitkan.");

            } 
            catch (DataTiketInvalidException e) {
                System.out.println("[DITOLAK] " + e.getMessage());
            } 
            catch (Exception e) {
                System.out.println("[ERROR SISTEM] Input tidak valid!");
            }

            System.out.print("Cetak tiket lain? (y/n): ");
            lanjut = input.nextLine();
        }

        System.out.println("\n=== REKAPITULASI TIKET ===");

        for (Tiket t : daftarTiket) {

            System.out.println("Kode Booking : " + t.getKodeTiket());
            System.out.println("Detail Jadwal : " + t.getJadwal());
            System.out.println("Total Harga : Rp " + t.hitungHarga());

            if (t instanceof LayananEksklusif) {
                LayananEksklusif layanan = (LayananEksklusif) t;
                System.out.println("Fasilitas : " + layanan.getFasilitasTambahan());
            }

            System.out.println("---------------------------");
        }
    }
}
