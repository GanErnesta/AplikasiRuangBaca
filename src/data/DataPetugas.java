/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;

import model.Petugas;
import java.util.ArrayList;
/**
 *
 * @author satri
 */
import java.util.ArrayList;
import java.util.Scanner;

public class DataPetugas {

    private ArrayList<Petugas> petugas;
    Scanner input = new Scanner(System.in);

    public DataPetugas() {
        petugas = new ArrayList<>();
    }

    // =========================
    // CREATE
    // =========================
    public void tambahPetugas() {

        System.out.println("\n=== TAMBAH DATA PETUGAS ===");

        String id = generateNikPetugas();
        System.out.println(
                "NIK Petugas : "
                        + id);

        System.out.print("Nama         : ");
        String nama = input.nextLine();

        System.out.print("No HP        : ");
        String noHp = input.nextLine();

        System.out.print("Username     : ");
        String username = input.nextLine();

        System.out.print("Password     : ");
        String password = input.nextLine();

        petugas.add(
                new Petugas(
                        id,
                        nama,
                        noHp,
                        username,
                        password));

        System.out.println("Data berhasil ditambahkan!");
    }

    // =========================
    // READ
    // =========================
    public void tampilkanPetugas() {

        if (petugas.isEmpty()) {

            System.out.println("Data petugas kosong!");
            return;
        }

        System.out.println("\n=== DATA PETUGAS ===");

        for (int i = 0; i < petugas.size(); i++) {

            System.out.println("Petugas ke-" + (i + 1));

            System.out.println("ID       : "
                    + petugas.get(i).getNik());

            System.out.println("Nama     : "
                    + petugas.get(i).getNama());

            System.out.println("No HP    : "
                    + petugas.get(i).getNoHp());

            System.out.println("Username : "
                    + petugas.get(i).getUserName());

            System.out.println("---------------------------");
        }
    }

    // =========================
    // UPDATE
    // =========================
    public void updatePetugas() {

        tampilkanPetugas();

        if (petugas.isEmpty()) {
            return;
        }

        System.out.print("\nPilih nomor petugas : ");
        int index = input.nextInt();
        input.nextLine();

        index = index - 1;

        if (index >= 0 && index < petugas.size()) {

            System.out.println("\n=== UPDATE DATA PETUGAS ===");

            System.out.print("Nama Baru      : ");
            String nama = input.nextLine();

            System.out.print("No HP Baru     : ");
            String noHp = input.nextLine();

            System.out.print("Username Baru  : ");
            String username = input.nextLine();

            System.out.print("Password Baru  : ");
            String password = input.nextLine();

            petugas.get(index).setNama(nama);
            petugas.get(index).setNoHp(noHp);
            petugas.get(index).setUserName(username);
            petugas.get(index).setPassword(password);

            System.out.println("Data berhasil diupdate!");

        } else {

            System.out.println("Nomor tidak ditemukan!");
        }
    }

    // =========================
    // DELETE
    // =========================
    public void hapusPetugas() {

        tampilkanPetugas();

        if (petugas.isEmpty()) {
            return;
        }

        System.out.print("\nPilih nomor petugas : ");
        int index = input.nextInt();
        input.nextLine();

        index = index - 1;

        if (index >= 0 && index < petugas.size()) {

            petugas.remove(index);

            System.out.println("Data berhasil dihapus!");

        } else {

            System.out.println("Nomor tidak ditemukan!");
        }
    }

    // =========================
    // SEARCH
    // =========================
    public void cariPetugas() {

        System.out.print("\nMasukkan nama petugas : ");
        String keyword = input.nextLine();

        boolean ditemukan = false;

        System.out.println("\n=== HASIL PENCARIAN ===");

        for (int i = 0; i < petugas.size(); i++) {

            if (petugas.get(i).getNama()
                    .toLowerCase()
                    .contains(keyword.toLowerCase())) {

                System.out.println("ID       : "
                        + petugas.get(i).getNik());

                System.out.println("Nama     : "
                        + petugas.get(i).getNama());

                System.out.println("No HP    : "
                        + petugas.get(i).getNoHp());

                System.out.println("Username : "
                        + petugas.get(i).getUserName());

                System.out.println("---------------------------");

                ditemukan = true;
            }
        }

        if (!ditemukan) {

            System.out.println("Data tidak ditemukan!");
        }
    }

    private String generateNikPetugas() {

        int nomor = petugas.size() + 1;

        return String.format(
                "P%03d",
                nomor);

    }
}