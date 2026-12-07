public class Dosen_05 extends Pegawai_05 {
    public String nidn;

    public Dosen_05() {
    }
    public Dosen_05(String nip, String nama, String nidn) {
        super(nip, nama);
        this.nidn = nidn;
    }
    public void displayInfo() {
        super.displayInfo();
        System.out.println("NIDN: " + nidn);
    }
    public void mengajar() {
        System.out.println("Membuat rencana pembelajaran");
        System.out.println("Menyusun materi");
        System.out.println("Melaksanakan PBM");
        System.out.println("Melakukan evaluasi");
    }
}
