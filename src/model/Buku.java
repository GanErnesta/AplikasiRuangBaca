package model;

import java.util.ArrayList;
import java.util.Scanner;

public class Buku {

    // ATTRIBUTE
    String kode;
    String judul;
    String pengarang;
    String penerbit;
    String tempatTerbit;

    // ARRAYLIST
    public static ArrayList<Buku> daftarBuku = new ArrayList<>();

    // SCANNER
    static Scanner input = new Scanner(System.in);

    // GENERATE KODE OTOMATIS
    static int nomorUrut = 1;

    public static String generateKodeBuku() {

        String kode = String.format("B3.24.%04d", nomorUrut);
        nomorUrut++;

        return kode;
    }

    // CONSTRUCTOR
    public Buku(String kode, String judul,
            String pengarang,
            String penerbit,
            String tempatTerbit) {
        this.kode = kode;
        this.judul = judul;
        this.pengarang = pengarang;
        this.penerbit = penerbit;
        this.tempatTerbit = tempatTerbit;
    }

    public Buku(String judul,
            String pengarang,
            String penerbit,
            String tempatTerbit) {

        this.kode = generateKodeBuku();
        this.judul = judul;
        this.pengarang = pengarang;
        this.penerbit = penerbit;
        this.tempatTerbit = tempatTerbit;
    }

    public static void inisialisasiDataBuku() {

        if (!daftarBuku.isEmpty()) {
            return;
        }

        daftarBuku.add(new Buku(
                "B3.21.005725",
                "Sistem Operasi",
                "Abas Ali Pangera, Dony Ariyus",
                "Andi Offset",
                "Yogyakarta"));

        daftarBuku.add(new Buku(
                "B3.22.007208",
                "Matematika Diskrit",
                "Rinaldi Munir",
                "Informatika",
                "Bandung"));
        daftarBuku.add(new Buku(
                "B3.21.006306",
                "Model-model Pengajaran dan Pembelajaran",
                "Miftahul Huda",
                "Pustaka Pelajar",
                "Yogyakarta"));
        daftarBuku.add(new Buku(
                "B3.15.002121",
                "Algoritma dan Struktur Data dalam BHS JAVA",
                "Adi Nugroho",
                "Andi Offset",
                "Yogyakarta"));

        daftarBuku.add(new Buku(
                "B3.21.006133",
                "Algoritma dan Struktur Data dalam Bahasa JAVA",
                "Adi Nugroho",
                "Andi Offset",
                "Yogyakarta"));
        daftarBuku.add(new Buku(
                "B3.18.002695",
                "Sistem Operasi",
                "Abas Ali Pangera, Dony Ariyus",
                "Andi Offset",
                "Yogyakarta"));

        daftarBuku.add(new Buku(
                "B3140001635",
                "PEMROGRAMAN BERORIENTASI OBJEK DENGAN BAHASA JAVA",
                "Fathurrochman",
                "UIN Malang",
                "Malang"));

        daftarBuku.add(new Buku(
                "B3182685",
                "BUKU PERTAMA BELAJAR PEMROGRAMAN JAVA UNTUK PEMULA",
                "Abdul Kadir",
                "Mediakom",
                "Yogyakarta"));
        daftarBuku.add(new Buku(
                "B3.22.007230",
                "Matematika Diskrit",
                "Rinaldi Munir",
                "Informatika",
                "Bandung"));

        daftarBuku.add(new Buku(
                "B3.21.005628",
                "Data Mining Untuk Klasifikasi dan Klasterisasi Data",
                "Suyanto",
                "Informatika",
                "Bandung"));
        daftarBuku.add(new Buku(
                "B3.22.007436",
                "Jaringan Komputer Menggunakan Pendekatan Praktis",
                "Kukuh Nugroho",
                "Mediatera",
                "Kebumen"));
    }

    // =========================
    // CREATE
    // =========================
    public static void tambahBuku() {

        System.out.println("\n=== TAMBAH DATA BUKU ===");

        // kode otomatis
        String kode = generateKodeBuku();

        System.out.print("Judul Buku      : ");
        String judul = input.nextLine();

        System.out.print("Nama Pengarang  : ");
        String pengarang = input.nextLine();

        System.out.print("Penerbit        : ");
        String penerbit = input.nextLine();

        System.out.print("Tempat Terbit   : ");
        String tempat = input.nextLine();

        Buku buku = new Buku(
                kode,
                judul,
                pengarang,
                penerbit,
                tempat);

        daftarBuku.add(buku);

        System.out.println("Data berhasil ditambahkan!");
        System.out.println("Kode Buku : " + kode);
    }

    // =========================
    // READ
    // =========================
    public static void tampilkanBuku() {

        System.out.println("\n=== DATA BUKU ===");

        if (daftarBuku.isEmpty()) {

            System.out.println("Data buku kosong!");
            return;
        }

        for (int i = 0; i < daftarBuku.size(); i++) {

            Buku buku = daftarBuku.get(i);

            System.out.println(
                    (i + 1) + ". " +
                            buku.kode + " | " +
                            buku.judul + " | " +
                            buku.pengarang + " | " +
                            buku.penerbit + " | " +
                            buku.tempatTerbit);
        }
    }

    // =========================
    // UPDATE
    // =========================
    public static void updateBuku() {

        tampilkanBuku();

        if (daftarBuku.isEmpty()) {
            return;
        }

        System.out.print("\nPilih nomor buku yang akan diupdate : ");
        int index = input.nextInt();
        input.nextLine();

        index = index - 1;

        if (index >= 0 && index < daftarBuku.size()) {

            Buku buku = daftarBuku.get(index);

            System.out.println("\n=== UPDATE DATA BUKU ===");

            System.out.print("Judul Baru      : ");
            buku.judul = input.nextLine();

            System.out.print("Pengarang Baru  : ");
            buku.pengarang = input.nextLine();

            System.out.print("Penerbit Baru   : ");
            buku.penerbit = input.nextLine();

            System.out.print("Tempat Baru     : ");
            buku.tempatTerbit = input.nextLine();

            System.out.println("Data berhasil diupdate!");

        } else {

            System.out.println("Nomor tidak ditemukan!");
        }
    }

    // =========================
    // DELETE
    // =========================
    public static void hapusBuku() {

        tampilkanBuku();

        if (daftarBuku.isEmpty()) {
            return;
        }

        System.out.print("\nPilih nomor buku yang akan dihapus : ");
        int index = input.nextInt();
        input.nextLine();

        index = index - 1;

        if (index >= 0 && index < daftarBuku.size()) {

            daftarBuku.remove(index);

            System.out.println("Data berhasil dihapus!");

        } else {

            System.out.println("Nomor tidak ditemukan!");
        }
    }

    // =========================
    // SEARCH
    // =========================
    public static void cariBuku() {

        System.out.print("\nMasukkan judul buku : ");
        String keyword = input.nextLine();

        boolean ditemukan = false;

        System.out.println("\n=== HASIL PENCARIAN ===");

        for (Buku buku : daftarBuku) {

            if (buku.judul.toLowerCase()
                    .contains(keyword.toLowerCase())) {

                System.out.println(
                        buku.kode + " | " +
                                buku.judul + " | " +
                                buku.pengarang + " | " +
                                buku.penerbit + " | " +
                                buku.tempatTerbit);

                ditemukan = true;
            }
        }

        if (!ditemukan) {

            System.out.println("Buku tidak ditemukan!");
        }
    }

    public String getKode() {
        return kode;
    }

    public String getJudul() {
        return judul;
    }

    public String getPengarang() {
        return pengarang;
    }

    public String getPenerbit() {
        return penerbit;
    }

    public String getTempatTerbit() {
        return tempatTerbit;
    }

    // =========================
    // CARI BUKU BERDASARKAN KODE
    // =========================
    public static Buku cariKodeBuku(String kodeCari) {

        for (Buku buku : daftarBuku) {

            if (buku.kode.equalsIgnoreCase(kodeCari)) {

                return buku;
            }

        }

        return null;
    }

}