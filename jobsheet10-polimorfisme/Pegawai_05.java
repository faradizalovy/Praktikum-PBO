public class Pegawai_05 {
    public String nip;
    public String nama;

    public Pegawai_05() {
    }
    public Pegawai_05(String nip, String nama) {
        this.nip = nip;
        this.nama = nama;
    }
    public void displayInfo() {
        System.out.println("NIP: " + nip);
        System.out.println("Nama: " + nama);
    }
}
