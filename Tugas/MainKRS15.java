package Tugas;

import java.util.Scanner;

public class MainKRS15 {

    public static void tampilkanMenu() {
        System.out.println("\n========================================");
        System.out.println("   ANTRIAN PERSETUJUAN KRS - DPA");
        System.out.println("========================================");
        System.out.println("1.  Tambah Mahasiswa ke Antrian");
        System.out.println("2.  Panggil Antrian (2 mahasiswa)");
        System.out.println("3.  Tampilkan Semua Antrian");
        System.out.println("4.  Tampilkan 2 Antrian Terdepan");
        System.out.println("5.  Tampilkan Antrian Paling Akhir");
        System.out.println("6.  Cek Antrian Kosong");
        System.out.println("7.  Cek Antrian Penuh");
        System.out.println("8.  Kosongkan Antrian");
        System.out.println("9.  Jumlah Antrian Saat Ini");
        System.out.println("10. Jumlah Sudah KRS");
        System.out.println("11. Jumlah Belum KRS");
        System.out.println("0.  Keluar");
        System.out.println("========================================");
        System.out.print("Pilih menu: ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AntrianKRS15 antrian = new AntrianKRS15(10); // max 10
        int pilihan;

        System.out.println("Selamat datang di Sistem Antrian KRS!");
        System.out.println("Kapasitas antrian: 10 | Batas DPA: 30 mahasiswa");

        do {
            tampilkanMenu();
            pilihan = sc.nextInt();
            sc.nextLine();

            switch (pilihan) {
                case 1:
                    if (antrian.isFull()) {
                        System.out.println("Antrian penuh! Tidak bisa menambah.");
                        break;
                    }
                    if (antrian.isDPAPenuh()) {
                        System.out.println("DPA sudah mencapai batas 30 mahasiswa!");
                        break;
                    }
                    System.out.print("NIM   : ");
                    String nim = sc.nextLine();
                    System.out.print("Nama  : ");
                    String nama = sc.nextLine();
                    System.out.print("Prodi : ");
                    String prodi = sc.nextLine();
                    System.out.print("Kelas : ");
                    String kelas = sc.nextLine();
                    Mahasiswa15 mhs = new Mahasiswa15(nim, nama, prodi, kelas);
                    antrian.tambahAntrian(mhs);
                    break;

                case 2:
                    antrian.panggilAntrian();
                    break;

                case 3:
                    antrian.tampilkanSemua();
                    break;

                case 4:
                    antrian.tampilkan2Terdepan();
                    break;

                case 5:
                    antrian.lihatAkhir();
                    break;

                case 6:
                    System.out.println(antrian.isEmpty()
                        ? "Antrian KOSONG."
                        : "Antrian TIDAK kosong.");
                    break;

                case 7:
                    System.out.println(antrian.isFull()
                        ? "Antrian PENUH."
                        : "Antrian belum penuh. Sisa: " + (10 - antrian.getJumlahAntrian()));
                    break;

                case 8:
                    antrian.kosongkanAntrian();
                    break;

                case 9:
                    System.out.println("Jumlah antrian saat ini : " + antrian.getJumlahAntrian());
                    System.out.println("Sisa kapasitas DPA      : " + antrian.getSisaKapasitasDPA());
                    break;

                case 10:
                    System.out.println("Jumlah mahasiswa sudah KRS: " + antrian.getTotalDilayani());
                    break;

                case 11:
                    System.out.println("Jumlah mahasiswa belum KRS (dalam antrian): " + antrian.getBelumKRS());
                    break;

                case 0:
                    System.out.println("\n--- Rekap Akhir ---");
                    System.out.println("Total sudah KRS  : " + antrian.getTotalDilayani());
                    System.out.println("Masih dalam antrian: " + antrian.getBelumKRS());
                    System.out.println("Terima kasih!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }

        } while (pilihan != 0);

        sc.close();
    }
}
