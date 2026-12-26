package laundry.model;

public class Pelanggan {

    private int idPelanggan;
    private Integer idPengguna;
    private String nama;
    private String noTelp;
    private String alamat;

    public Pelanggan() {
    }

    public Pelanggan(int idPelanggan, Integer idPengguna,
                     String nama, String noTelp, String alamat) {
        this.idPelanggan = idPelanggan;
        this.idPengguna = idPengguna;
        this.nama = nama;
        this.noTelp = noTelp;
        this.alamat = alamat;
    }

    public int getIdPelanggan() {
        return idPelanggan;
    }

    public void setIdPelanggan(int idPelanggan) {
        this.idPelanggan = idPelanggan;
    }

    public Integer getIdPengguna() {
        return idPengguna;
    }

    public void setIdPengguna(Integer idPengguna) {
        this.idPengguna = idPengguna;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNoTelp() {
        return noTelp;
    }

    public void setNoTelp(String noTelp) {
        this.noTelp = noTelp;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }
}
