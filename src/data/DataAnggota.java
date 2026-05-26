package data;

import java.util.ArrayList;
import java.util.Scanner;

import model.Anggota;
import model.Petugas;

public class DataAnggota {
    private ArrayList<Anggota> anggota;
    Scanner input = new Scanner(System.in);

    public DataAnggota() {
        anggota = new ArrayList<>();
    }

    public ArrayList<Anggota> data() {
        anggota.add(new Anggota("225150601111001", "IMMANUEL CAECILIO SATRIO WIBOWO", "2022", "Ilmu Komputer",
                "Teknik Informatika", "Sarjana", "Teknik Komputer", "Seleksi Nasional Berdasarkan Tes"));
        anggota.add(new Anggota("225150700111004", "VITO NARAYA", "2022", "Ilmu Komputer", "Teknik Informatika",
                "Sarjana", "Teknik Komputer", "Seleksi Mandiri"));
        anggota.add(new Anggota("225150707111004", "MUHAMMAD RIFKY WIDIAWAN", "2022", "Ilmu Komputer",
                "Teknik Informatika", "Sarjana", "Teknik Komputer", "Seleksi Nasional Berdasarkan Tes"));
        anggota.add(new Anggota("225150707111051", "Dimas Apta Zulfikri", "2022", "Ilmu Komputer", "Sistem Informasi",
                "Sarjana", "Teknologi Informasi", "Seleksi Nasional Berdasarkan Prestasi"));

        anggota.add(new Anggota("235150600111001", "FIRZA AURELIA ISKANDAR", "2023", "Ilmu Komputer",
                "Sistem Informasi", "Sarjana", "Teknologi Informasi", "Seleksi Nasional Berdasarkan Prestasi"));
        anggota.add(new Anggota("235150600111003", "YESSI ZAMIRA TRIANDANI", "2023", "Ilmu Komputer",
                "Sistem Informasi", "Sarjana", "Pendidikan Teknologi Informasi", "Seleksi Mandiri"));
        anggota.add(new Anggota("235150600111004", "NAYLAH YASMIN ARIFIN", "2023", "Ilmu Komputer", "Sistem Informasi",
                "Sarjana", "Teknologi Informasi", "Seleksi Mandiri"));
        anggota.add(new Anggota("235150600111005", "ZAHRA KUVITA ABERLIN", "2023", "Ilmu Komputer",
                "Teknik Informatika", "Magister", "Ilmu Komputer", "Seleksi Kelas Reguler I"));
        anggota.add(
                new Anggota("235150600111006", "ELVIRA ROSA KHOIRUNNISA", "2023", "Ilmu Komputer", "Sistem Informasi",
                        "Sarjana", "Pendidikan Teknologi Informasi", "Seleksi Nasional Berdasarkan Prestasi"));
        anggota.add(new Anggota("235150600111008", "SALWA RAHMADHANI ANGI", "2023", "Ilmu Komputer", "Sistem Informasi",
                "Sarjana", "Pendidikan Teknologi Informasi", "Seleksi Nasional Berdasarkan Prestasi"));
        anggota.add(new Anggota("235150600111009", "FAZA RACHMAH AKILAH", "2023", "Ilmu Komputer", "Teknik Informatika",
                "Sarjana", "Teknik Komputer", "Seleksi Nasional Berdasarkan Prestasi"));
        anggota.add(new Anggota("235150600111010", "MOCHAMAD ALI DRAJAD PRIYO WIBOWO", "2023", "Ilmu Komputer",
                "Sistem Informasi", "Sarjana", "Teknologi Informasi", "Seleksi Nasional Berdasarkan Prestasi"));
        anggota.add(new Anggota("235150600111011", "ISRI AMIRUL HAQ", "2023", "Ilmu Komputer", "Sistem Informasi",
                "Sarjana", "Teknologi Informasi", "Seleksi Nasional Berdasarkan Tes"));
        anggota.add(new Anggota("235150600111012", "DANDY AL-FARISI NATANEGARA", "2023", "Ilmu Komputer",
                "Teknik Informatika", "Sarjana", "Teknik Informatika", "Seleksi Nasional Berdasarkan Prestasi"));
        anggota.add(new Anggota("235150600111013", "YUVEN REKSA PRATAMA", "2023", "Ilmu Komputer", "Teknik Informatika",
                "Sarjana", "Teknik Komputer", "Seleksi Mandiri"));
        anggota.add(new Anggota("235150600111016", "RAIHAN FAROOS SEMESTA EFFENDI", "2023", "Ilmu Komputer",
                "Teknik Informatika", "Sarjana", "Teknik Komputer", "Seleksi Mandiri"));
        anggota.add(new Anggota("235150600111020", "MEGA PUTRI HARDIANIK PRASEKTIYO", "2023", "Ilmu Komputer",
                "Teknik Informatika", "Magister", "Ilmu Komputer", "Seleksi Kelas Reguler I"));
        anggota.add(new Anggota("235150600111029", "HILWA MUHTAR", "2023", "Ilmu Komputer", "Teknik Informatika",
                "Sarjana", "Teknik Komputer", "Seleksi Nasional Berdasarkan Prestasi"));
        anggota.add(new Anggota("235150600111033", "Anisah Khansa Zhafirah", "2023", "Ilmu Komputer",
                "Sistem Informasi", "Sarjana", "Teknologi Informasi", "Seleksi Mandiri"));
        anggota.add(new Anggota("235150600111034", "EVIDA NUR CHURIN'IN", "2023", "Ilmu Komputer", "Sistem Informasi",
                "Sarjana", "Teknologi Informasi", "Seleksi Mandiri"));

        anggota.add(new Anggota("235150601111001", "IBADUN NAZRATUL LATHIFAH", "2023", "Ilmu Komputer",
                "Sistem Informasi", "Sarjana", "Pendidikan Teknologi Informasi", "Seleksi Mandiri"));
        anggota.add(new Anggota("235150601111004", "AMALIYAH SYAHIDATUN NI'MAH", "2023", "Ilmu Komputer",
                "Teknik Informatika", "Magister", "Ilmu Komputer", "Seleksi Kelas Reguler I"));
        anggota.add(new Anggota("235150601111005", "VANESSA DEWI AGUSTINA", "2023", "Ilmu Komputer",
                "Teknik Informatika", "Sarjana", "Teknik Informatika", "Seleksi Nasional Berdasarkan Prestasi"));
        anggota.add(new Anggota("235150601111006", "CINDI JINGGA FEBRIANTI", "2023", "Ilmu Komputer",
                "Teknik Informatika", "Magister", "Ilmu Komputer", "Seleksi Kelas Reguler I"));
        anggota.add(new Anggota("235150601111008", "NURFIKA ALFIANINGRUM", "2023", "Ilmu Komputer",
                "Teknik Informatika", "Sarjana", "Teknik Informatika", "Seleksi Nasional Berdasarkan Prestasi"));
        anggota.add(new Anggota("235150601111009", "MUHAMMAD MUNIF HAMDAN", "2023", "Ilmu Komputer", "Sistem Informasi",
                "Sarjana", "Pendidikan Teknologi Informasi", "Seleksi Nasional Berdasarkan Prestasi"));
        anggota.add(new Anggota("235150601111012", "NISA AULIA HARISMADANI", "2023", "Ilmu Komputer",
                "Sistem Informasi", "Sarjana", "Pendidikan Teknologi Informasi", "Seleksi Nasional Berdasarkan Tes"));
        anggota.add(new Anggota("235150601111013", "DIVA REGITA HARISTANTI", "2023", "Ilmu Komputer",
                "Sistem Informasi", "Sarjana", "Pendidikan Teknologi Informasi", "Seleksi Nasional Berdasarkan Tes"));
        anggota.add(new Anggota("235150601111014", "TEODULUS VALLENT ARVIANDI", "2023", "Ilmu Komputer",
                "Sistem Informasi", "Sarjana", "Teknologi Informasi", "Seleksi Nasional Berdasarkan Prestasi"));
        anggota.add(new Anggota("235150601111015", "JIHAN NURLITHA SARI", "2023", "Ilmu Komputer", "Sistem Informasi",
                "Sarjana", "Pendidikan Teknologi Informasi", "Seleksi Nasional Berdasarkan Tes"));
        anggota.add(new Anggota("235150601111028", "MAULANA KUNIATI", "2023", "Ilmu Komputer", "Sistem Informasi",
                "Sarjana", "Pendidikan Teknologi Informasi", "Seleksi Nasional Berdasarkan Tes"));
        anggota.add(new Anggota("235150601111030", "CHARELI FARA AS ZAHRA", "2023", "Ilmu Komputer", "Sistem Informasi",
                "Sarjana", "Sistem Informasi", "Seleksi Mandiri"));
        anggota.add(new Anggota("235150601111041", "RIZWANDA KEYSHA CAHYA PUTRA", "2023", "Ilmu Komputer",
                "Sistem Informasi", "Sarjana", "Pendidikan Teknologi Informasi", "Seleksi Nasional Berdasarkan Tes"));

        anggota.add(new Anggota("235150607111002", "EKA CHANDRA WINATA", "2023", "Ilmu Komputer", "Sistem Informasi",
                "Sarjana", "Teknologi Informasi", "Seleksi Nasional Berdasarkan Prestasi"));
        anggota.add(new Anggota("235150607111003", "BERLIAN DAVIS DWI MUBAROK", "2023", "Ilmu Komputer",
                "Sistem Informasi", "Sarjana", "Pendidikan Teknologi Informasi", "Seleksi Mandiri"));
        anggota.add(new Anggota("235150607111004", "MUHAFI RIFKA PRATAMA", "2023", "Ilmu Komputer", "Sistem Informasi",
                "Sarjana", "Teknologi Informasi", "Seleksi Nasional Berdasarkan Prestasi"));
        anggota.add(new Anggota("235150607111005", "NAFASYAH RIZKY ANANDITA", "2023", "Ilmu Komputer",
                "Teknik Informatika", "Magister", "Ilmu Komputer", "Seleksi Kelas Reguler I"));
        anggota.add(
                new Anggota("235150607111006", "JATI YUANA MARTA WIBAWA", "2023", "Ilmu Komputer", "Sistem Informasi",
                        "Sarjana", "Pendidikan Teknologi Informasi", "Seleksi Nasional Berdasarkan Prestasi"));
        anggota.add(new Anggota("235150607111007", "ALEXANDER IMANUEL WIDIANARKO", "2023", "Ilmu Komputer",
                "Sistem Informasi", "Sarjana", "Pendidikan Teknologi Informasi",
                "Seleksi Nasional Berdasarkan Prestasi"));
        anggota.add(new Anggota("235150607111007", "BILAL", "2023", "Ilmu Komputer", "Teknik Informatika", "Sarjana",
                "Teknik Komputer", "Seleksi Nasional Berdasarkan Tes"));
        anggota.add(new Anggota("235150607111013", "AURAH MADANIYAH NAWAZILL", "2023", "Ilmu Komputer",
                "Teknik Informatika", "Sarjana", "Teknik Komputer", "Seleksi Nasional Berdasarkan Tes"));
        anggota.add(new Anggota("235150607111019", "FRIZQY ZISTIN ROLLIN PANDEY", "2023", "Ilmu Komputer",
                "Sistem Informasi", "Sarjana", "Teknologi Informasi", "Seleksi Nasional Berdasarkan Prestasi"));
        anggota.add(new Anggota("235150607111026", "M. AGIEL MUTAHHARI", "2023", "Ilmu Komputer", "Sistem Informasi",
                "Sarjana", "Teknologi Informasi", "Seleksi Nasional Berdasarkan Tes"));
        anggota.add(new Anggota("235150607111029", "WISNU IBNU MUTTAQIEM", "2023", "Ilmu Komputer",
                "Teknik Informatika", "Sarjana", "Teknik Informatika", "Seleksi Nasional Berdasarkan Prestasi"));
        return anggota;
    }

    public ArrayList<Anggota> getAnggota() {

        return anggota;

    }

    // =========================
    // CREATE
    // =========================
    public void tambahAnggota() {

        System.out.println("\n=== TAMBAH DATA ANGGOTA ===");

        System.out.print("NIM Anggota      : ");
        String id = input.nextLine();

        System.out.print("Nama            : ");
        String nama = input.nextLine();

        System.out.print("Angkatan        : ");
        String angkatan = input.nextLine();

        System.out.print("Fakultas        : ");
        String fakultas = input.nextLine();

        System.out.print("Departemen      : ");
        String departemen = input.nextLine();

        System.out.print("Strata          : ");
        String strata = input.nextLine();

        System.out.print("Program Studi   : ");
        String programStudi = input.nextLine();

        System.out.print("Jalur Masuk     : ");
        String jalurMasuk = input.nextLine();

        anggota.add(new Anggota(
                id,
                nama,
                angkatan,
                fakultas,
                departemen,
                strata,
                programStudi,
                jalurMasuk));

        System.out.println("Data anggota berhasil ditambahkan!");
    }

    // =========================
    // READ
    // =========================
    public void cetakDataAnggota() {

        System.out.println("\n===== DAFTAR ANGGOTA =====");

        if (anggota.isEmpty()) {

            System.out.println("Data anggota kosong.");
            return;
        }

        for (int i = 0; i < anggota.size(); i++) {

            Anggota a = anggota.get(i);

            System.out.println("\nAnggota ke-" + (i + 1));
            System.out.println("ID Anggota    : " + a.getId());
            System.out.println("Nama          : " + a.getNama());
            System.out.println("Angkatan      : " + a.getAngkatan());
            System.out.println("Fakultas      : " + a.getFakultas());
            System.out.println("Departemen    : " + a.getDepartemen());
            System.out.println("Strata        : " + a.getStrata());
            System.out.println("Program Studi : " + a.getProgramStudi());
            System.out.println("Jalur Masuk   : " + a.getSeleksiMasuk());

            System.out.println("--------------------------------");
        }
    }

    // =========================
    // UPDATE
    // =========================
    public void updateAnggota() {

        cetakDataAnggota();

        if (anggota.isEmpty()) {
            return;
        }

        System.out.print("\nPilih nomor anggota : ");
        int index = input.nextInt();
        input.nextLine();

        index = index - 1;

        if (index >= 0 && index < anggota.size()) {

            Anggota a = anggota.get(index);

            System.out.println("\n=== UPDATE DATA ANGGOTA ===");

            System.out.print("Nama Baru            : ");
            a.setNama(input.nextLine());

            System.out.print("Angkatan Baru        : ");
            a.setAngkatan(input.nextLine());

            System.out.print("Fakultas Baru        : ");
            a.setFakultas(input.nextLine());

            System.out.print("Departemen Baru      : ");
            a.setDepartemen(input.nextLine());

            System.out.print("Strata Baru          : ");
            a.setStrata(input.nextLine());

            System.out.print("Program Studi Baru   : ");
            a.setProgramStudi(input.nextLine());

            System.out.print("Jalur Masuk Baru     : ");
            a.setSeleksiMasuk(input.nextLine());

            System.out.println("Data berhasil diupdate!");

        } else {

            System.out.println("Nomor tidak ditemukan!");
        }
    }

    // =========================
    // DELETE
    // =========================
    public void hapusAnggota() {

        cetakDataAnggota();

        if (anggota.isEmpty()) {
            return;
        }

        System.out.print("\nPilih nomor anggota yang dihapus : ");
        int index = input.nextInt();
        input.nextLine();

        index = index - 1;

        if (index >= 0 && index < anggota.size()) {

            anggota.remove(index);

            System.out.println("Data berhasil dihapus!");

        } else {

            System.out.println("Nomor tidak ditemukan!");
        }
    }

    // =========================
    // SEARCH
    // =========================
    public void cariAnggota() {

        System.out.print("\nMasukkan nama anggota : ");
        String keyword = input.nextLine();

        boolean ditemukan = false;

        System.out.println("\n===== HASIL PENCARIAN =====");

        for (Anggota a : anggota) {

            if (a.getNama().toLowerCase()
                    .contains(keyword.toLowerCase())) {

                System.out.println("ID      : " + a.getId());
                System.out.println("Nama    : " + a.getNama());
                System.out.println("Prodi   : " + a.getProgramStudi());

                System.out.println("--------------------------");

                ditemukan = true;
            }
        }

        if (!ditemukan) {

            System.out.println("Data tidak ditemukan!");
        }
    }

}
