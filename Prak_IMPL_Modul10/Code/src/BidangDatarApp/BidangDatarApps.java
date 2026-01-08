package BidangDatarApp;

import java.util.Scanner;
import BidangDatarApp.Segitiga;


public class BidangDatarApps {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Pilih Bidang Datar:");
        System.out.println("1. Lingkaran");
        System.out.println("2. Persegi");
        System.out.println("3. Persegi Panjang");
        System.out.println("4. Segitiga");
        int pilihBidang = input.nextInt();

        BidangDatar bidangDatar = createBidangDatar(pilihBidang);

        if (bidangDatar != null) {
            System.out.println("Masukkan Parameter:");
            if (bidangDatar instanceof Lingkaran) {
                System.out.println("Masukkan Jari-jari Lingkaran:");
                double jariJari = input.nextDouble();
                bidangDatar.setAttribute(jariJari);
            } else if (bidangDatar instanceof Persegi) {
                System.out.println("Masukkan Sisi Persegi:");
                double sisi = input.nextDouble();
                bidangDatar.setAttribute(sisi);
            } else if (bidangDatar instanceof PersegiPanjang) {
                System.out.println("Masukkan Panjang Persegi Panjang:");
                double panjang = input.nextDouble();
                ((PersegiPanjang) bidangDatar).setAttribute(panjang);
                System.out.println("Masukkan Lebar Persegi Panjang:");
                double lebar = input.nextDouble();
                ((PersegiPanjang) bidangDatar).setLebar(lebar);
            } else if (bidangDatar instanceof Segitiga) {
                System.out.println("Masukkan Alas Segitiga:");
                double alas = input.nextDouble();
                System.out.println("Masukkan Tinggi Segitiga:");
                double tinggi = input.nextDouble();
                System.out.println("Masukkan Sisi Miring Segitiga:");
                double sisiMiring = input.nextDouble();
                ((Segitiga) bidangDatar).setAttributes(alas, tinggi, sisiMiring);
            }

            System.out.println("Pilih Hitung:");
            System.out.println("1. Keliling");
            System.out.println("2. Luas");
            int pilihHitung = input.nextInt();

            calculate(bidangDatar, pilihHitung);
        } else {
            System.out.println("Pilihan bidang datar tidak valid.");
        }
    }

    public static BidangDatar createBidangDatar(int pilihBidang) {
        switch (pilihBidang) {
            case 1: return new Lingkaran();
            case 2: return new Persegi();
            case 3: return new PersegiPanjang();
            case 4: return new Segitiga();
            default: return null;
        }
    }

    public static void calculate(BidangDatar bidangDatar, int pilihHitung) {
        if (pilihHitung == 1) {
            System.out.println("Keliling: " + bidangDatar.keliling());
        } else if (pilihHitung == 2) {
            System.out.println("Luas: " + bidangDatar.luas());
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }
}
