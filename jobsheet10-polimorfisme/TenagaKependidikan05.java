public class TenagaKependidikan05 extends Pegawai_05 {
    public String kategori;

    public TenagaKependidikan05() {

    }
    public TenagaKependidikan05(String nip, String nama, String kategori) {
        super(nip, nama);
        this.kategori = kategori;
    }
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Kategori: " + kategori);
    }
}
