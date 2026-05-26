package model;

public class Anggota {
    private String Id;
    private String nama;
    private String angkatan;
    private String fakultas;
    private String departemen;
    private String strata;
    private String programStudi;
    private String seleksiMasuk;

    public Anggota() {
    }
    
    public Anggota(String Id, String nama, String angkatan, String fakultas, String departemen, String strata, String programStudi, String seleksiMasuk){
        this.Id = Id;
        this.nama = nama;
        this.angkatan = angkatan;
        this.fakultas = fakultas;
        this.departemen = departemen;
        this.strata = strata;
        this.programStudi = programStudi;
        this.seleksiMasuk = seleksiMasuk;
    }   

    public String getId() {
        return Id;
    }

    public void setId(String Id) {
        this.Id = Id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getAngkatan() {
        return angkatan;
    }

    public void setAngkatan(String angkatan) {
        this.angkatan = angkatan;
    }

    public String getFakultas() {
        return fakultas;
    }

    public void setFakultas(String fakultas) {
        this.fakultas = fakultas;
    }

    public String getDepartemen() {
        return departemen;
    }

    public void setDepartemen(String departemen) {
        this.departemen = departemen;
    }
    public String getStrata() {
        return strata;
    }

    public void setStrata(String strata) {
        this.strata = strata;
    }
    public String getProgramStudi() {
        return programStudi;
    }

    public void setProgramStudi(String programStudi) {
        this.programStudi = programStudi;
    }
    public String getSeleksiMasuk() {
        return seleksiMasuk;
    }
    public void setSeleksiMasuk(String seleksiMasuk) {
        this.seleksiMasuk = seleksiMasuk;
    } 
}
 

