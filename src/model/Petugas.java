/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author satri
 */
public class Petugas {
    /*
        NIK	NAMA	NO HP	USERNAME	PASSWORD
    */
    private String nik;
    private String nama;
    private String noHp;
    private String userName;
    private String password;

    public Petugas() {
    }

    public Petugas(String nik, String nama, String noHp, String userName, String password) {
        this.nik = nik;
        this.nama = nama;
        this.noHp = noHp;
        this.userName = userName;
        this.password = password;
    }

    public String getNik() {
        return nik;
    }

    public void setNik(String nik) {
        this.nik = nik;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNoHp() {
        return noHp;
    }

    public void setNoHp(String noHp) {
        this.noHp = noHp;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    
    
}
