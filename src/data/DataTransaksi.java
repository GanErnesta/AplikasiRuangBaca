package data;

import model.Anggota;
import model.Buku;
import model.TransaksiBuku;

import java.util.ArrayList;
import java.util.Scanner;

public class DataTransaksi {

    ArrayList<TransaksiBuku> transaksi =
            new ArrayList<>();

    Scanner input =
            new Scanner(System.in);

    // =========================
    // TAMBAH TRANSAKSI
    // =========================
    public void tambahTransaksi(
            DataAnggota dataAnggota) {

        System.out.println(
                "\n=== DAFTAR ANGGOTA ===");

        dataAnggota.cetakDataAnggota();

        System.out.println(
                "\n=== PEMINJAMAN BUKU ===");

        System.out.print(
                "ID Anggota : ");

        String anggota =
                input.nextLine();

        // cari nama anggota
        String namaAnggota =
                "Tidak ditemukan";

        for (Anggota a :
                dataAnggota.getAnggota()) {

            if (a.getId()
                    .equals(anggota)) {

                namaAnggota =
                        a.getNama();

                break;
            }
        }

        System.out.println(
                "\n=== DAFTAR BUKU ===");

        Buku.tampilkanBuku();

        System.out.print(
                "Kode Buku : ");

        String buku =
                input.nextLine();

        // cari judul buku
        String judulBuku =
                "Tidak ditemukan";

        for (Buku b :
                Buku.daftarBuku) {

            if (b.getKode()
                    .equals(buku)) {

                judulBuku =
                        b.getJudul();

                break;
            }
        }

        System.out.print(
                "NIK Petugas : ");

        String petugas =
                input.nextLine();

        System.out.print(
                "Tanggal Pinjam : ");

        String pinjam =
                input.nextLine();

        System.out.print(
                "Tanggal Harus Kembali : ");

        String kembali =
                input.nextLine();

        transaksi.add(

                new TransaksiBuku(
                        anggota,
                        buku,
                        petugas,
                        pinjam,
                        kembali,
                        "-"
                )
        );

        System.out.println(
                "\n=== PEMINJAMAN BERHASIL ===");

        System.out.println(
                "Nama Peminjam : "
                        + namaAnggota);

        System.out.println(
                "ID Anggota : "
                        + anggota);

        System.out.println(
                "Judul Buku : "
                        + judulBuku);

        System.out.println(
                "Kode Buku : "
                        + buku);

        System.out.println(
                "Petugas : "
                        + petugas);

        System.out.println(
                "Tanggal Pinjam : "
                        + pinjam);

        System.out.println(
                "Tanggal Harus Kembali : "
                        + kembali);
    }

    // =========================
    // TAMPIL TRANSAKSI
    // =========================
    public void tampilTransaksi() {

        System.out.println(
                "\n=== DATA TRANSAKSI ===");

        if (transaksi.isEmpty()) {

            System.out.println(
                    "Belum ada transaksi");

            return;
        }

        for (TransaksiBuku t :
                transaksi) {

            String judulBuku =
                    "Tidak ditemukan";

            // cari judul dari kode
            for (Buku b :
                    Buku.daftarBuku) {

                if (b.getKode()
                        .equals(
                                t.getKodeBuku())) {

                    judulBuku =
                            b.getJudul();

                    break;
                }
            }

            System.out.println(

                    t.getIdAnggota()

                            + " | "

                            + judulBuku

                            + " | "

                            + t.getNikPetugas()

                            + " | "

                            + t.getTanggalPinjam()

                            + " | "

                            + t.getTanggalHarusKembali()

                            + " | "

                            + t.getTanggalKembali()

            );

        }

    }

    // =========================
    // PENGEMBALIAN
    // =========================
    public void pengembalian() {

        System.out.print(
                "ID Anggota : ");

        String anggota =
                input.nextLine();

        System.out.print(
                "Kode Buku : ");

        String buku =
                input.nextLine();

        System.out.print(
                "Tanggal Kembali : ");

        String kembali =
                input.nextLine();

        for (TransaksiBuku t :
                transaksi) {

            if (

                    t.getIdAnggota()
                            .equals(
                                    anggota)

                            &&

                            t.getKodeBuku()
                                    .equals(
                                            buku)

            ) {

                t.setTanggalKembali(
                        kembali);

                System.out.println(
                        "Pengembalian berhasil");

                return;
            }
        }

        System.out.println(
                "Data tidak ditemukan");

    }

    // =========================
    // HAPUS TRANSAKSI
    // =========================
    public void hapusTransaksi() {

        System.out.print(
                "ID Anggota : ");

        String anggota =
                input.nextLine();

        System.out.print(
                "Kode Buku : ");

        String buku =
                input.nextLine();

        boolean ditemukan =
                false;

        for (int i = 0;
                i < transaksi.size();
                i++) {

            TransaksiBuku t =
                    transaksi.get(i);

            if (

                    t.getIdAnggota()
                            .equals(
                                    anggota)

                            &&

                            t.getKodeBuku()
                                    .equals(
                                            buku)

            ) {

                transaksi.remove(i);

                ditemukan = true;

                System.out.println(
                        "Transaksi berhasil dihapus");

                break;
            }
        }

        if (!ditemukan) {

            System.out.println(
                    "Transaksi tidak ditemukan");
        }

    }

}