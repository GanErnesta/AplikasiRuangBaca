package model;

public class TransaksiBuku {

    private String idAnggota;
    private String kodeBuku;
    private String nikPetugas;

    private String tanggalPinjam;
    private String tanggalHarusKembali;
    private String tanggalKembali;

    public TransaksiBuku(
            String idAnggota,
            String kodeBuku,
            String nikPetugas,
            String tanggalPinjam,
            String tanggalHarusKembali,
            String tanggalKembali
    ){

        this.idAnggota=idAnggota;
        this.kodeBuku=kodeBuku;
        this.nikPetugas=nikPetugas;

        this.tanggalPinjam=tanggalPinjam;
        this.tanggalHarusKembali=tanggalHarusKembali;
        this.tanggalKembali=tanggalKembali;
    }

    public String getIdAnggota() {
        return idAnggota;
    }

    public String getKodeBuku() {
        return kodeBuku;
    }

    public String getNikPetugas() {
        return nikPetugas;
    }

    public String getTanggalPinjam() {
        return tanggalPinjam;
    }

    public String getTanggalHarusKembali() {
        return tanggalHarusKembali;
    }

    public String getTanggalKembali() {
        return tanggalKembali;
    }

    public void setTanggalKembali(String tanggalKembali) {
        this.tanggalKembali = tanggalKembali;
    }

}