package id.ac.unp.ft.informatika.psb.uasfirebase;

public class User {
    private String nim;
    private String nama;

    public User() {
        // Default constructor required for Firebase
    }

    public User(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }
}
