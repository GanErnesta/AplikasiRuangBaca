/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aplikasiruangbaca;
import java.util.Scanner;

import data.DataAnggota;
import data.DataPetugas;
import data.DataTransaksi;
import model.Buku;

public class AplikasiRuangBaca {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        int mainMenu;
        int subMenu;
        Buku buku = null;

        DataPetugas petugas = new DataPetugas();

        DataAnggota anggota = new DataAnggota();

        DataTransaksi transaksi = new DataTransaksi();

        anggota.data();

        Buku.inisialisasiDataBuku();
        do {

            System.out.println("\n==============================");
            System.out.println("          MAIN MENU");
            System.out.println("==============================");
            System.out.println("1. Manajemen Data Buku");
            System.out.println("2. Manajemen Data Anggota");
            System.out.println("3. Manajemen Petugas");
            System.out.println("4. Manajemen Transaksi Peminjaman");
            System.out.println("0. Keluar");
            System.out.print("Pilih Menu : ");

            mainMenu = input.nextInt();
            input.nextLine();

            switch (mainMenu) {

                // =========================
                // MENU DATA BUKU
                // =========================
                case 1:
                    Buku.inisialisasiDataBuku();

                    do {

                        System.out.println("\n=== MANAJEMEN DATA BUKU ===");
                        System.out.println("1. CREATE");
                        System.out.println("2. READ");
                        System.out.println("3. UPDATE");
                        System.out.println("4. DELETE");
                        System.out.println("5. SEARCH");
                        System.out.println("0. Kembali");
                        System.out.print("Pilih Sub Menu : ");

                        subMenu = input.nextInt();
                        input.nextLine();

                        switch (subMenu) {

                            case 1:
                                System.out.println("CREATE DATA BUKU");
                                Buku.tambahBuku();
                                break;

                            case 2:
                                System.out.println("READ DATA BUKU");
                                Buku.tampilkanBuku();
                                break;

                            case 3:
                                System.out.println("UPDATE DATA BUKU");
                                Buku.updateBuku();
                                break;

                            case 4:
                                System.out.println("DELETE DATA BUKU");
                                Buku.hapusBuku();
                                break;

                            case 5:
                                System.out.println("SEARCH DATA BUKU");
                                Buku.cariBuku();
                                break;

                            case 0:
                                System.out.println("Kembali ke Main Menu");
                                break;

                            default:
                                System.out.println("Menu tidak tersedia");
                        }

                    } while (subMenu != 0);

                    break;

                // =========================
                // MENU DATA ANGGOTA
                // =========================
                case 2:

                    do {

                        System.out.println("\n=== MANAJEMEN DATA ANGGOTA ===");
                        System.out.println("1. CREATE");
                        System.out.println("2. READ");
                        System.out.println("3. UPDATE");
                        System.out.println("4. DELETE");
                        System.out.println("5. SEARCH");
                        System.out.println("0. Kembali");

                        System.out.print(
                                "Pilih Sub Menu : ");

                        subMenu = input.nextInt();

                        input.nextLine();

                        switch (subMenu) {

                            case 1:

                                anggota.tambahAnggota();

                                break;

                            case 2:

                                anggota.cetakDataAnggota();

                                break;

                            case 3:

                                anggota.updateAnggota();

                                break;

                            case 4:

                                anggota.hapusAnggota();

                                break;

                            case 5:

                                anggota.cariAnggota();

                                break;

                            case 0:

                                break;

                        }

                    } while (subMenu != 0);

                    break;

                // =========================
                // MENU PETUGAS
                // =========================
                case 3:

                    do {

                        System.out.println("\n=== MANAJEMEN PETUGAS ===");
                        System.out.println("1. CREATE");
                        System.out.println("2. READ");
                        System.out.println("3. UPDATE");
                        System.out.println("4. DELETE");
                        System.out.println("5. SEARCH");
                        System.out.println("0. Kembali");
                        System.out.print("Pilih Sub Menu : ");

                        subMenu = input.nextInt();
                        input.nextLine();

                        switch (subMenu) {

                            case 1:
                                System.out.println("CREATE PETUGAS");
                                petugas.tambahPetugas();
                                break;

                            case 2:
                                System.out.println("READ PETUGAS");
                                petugas.tampilkanPetugas();
                                break;

                            case 3:
                                System.out.println("UPDATE PETUGAS");
                                petugas.updatePetugas();
                                break;

                            case 4:
                                System.out.println("DELETE PETUGAS");
                                petugas.hapusPetugas();
                                break;

                            case 5:
                                System.out.println("SEARCH PETUGAS");
                                petugas.cariPetugas();
                                break;

                            case 0:
                                System.out.println("Kembali ke Main Menu");
                                break;

                            default:
                                System.out.println("Menu tidak tersedia");
                        }

                    } while (subMenu != 0);

                    break;

                // =========================
                // MENU TRANSAKSI
                // =========================
                case 4:

                    do {

                        System.out.println(
                                "\n=== TRANSAKSI PEMINJAMAN ===");

                        System.out.println(
                                "1. Pinjam Buku");

                        System.out.println(
                                "2. Lihat Transaksi");

                        System.out.println(
                                "3. Pengembalian");

                        System.out.println(
                                "4. Hapus Transaksi");

                        System.out.println(
                                "0. Kembali");

                        System.out.print(
                                "Pilih : ");

                        subMenu = input.nextInt();

                        input.nextLine();

                        switch (subMenu) {

                            case 1:

                                transaksi.tambahTransaksi(anggota);

                                break;

                            case 2:

                                transaksi.tampilTransaksi();

                                break;

                            case 3:

                                transaksi.pengembalian();

                                break;

                            case 4:

                                transaksi.hapusTransaksi();

                                break;

                            case 0:

                                break;

                            default:

                                System.out.println(
                                        "Menu tidak ada");

                        }

                    } while (subMenu != 0);

                    break;

                case 0:
                    System.out.println("Program selesai");
                    break;

                default:
                    System.out.println("Menu tidak tersedia");
            }

        } while (mainMenu != 0);
    }
}
