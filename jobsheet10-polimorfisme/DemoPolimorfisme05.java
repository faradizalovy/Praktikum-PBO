public class DemoPolimorfisme05 {
     public static void main(String[] args) {
        Dosen_05 dosen1 = new Dosen_05("19940201", "Widia, S.Kom. M.Kom", "199402");
        TenagaKependidikan05 tendik1 = new TenagaKependidikan05("19750301", "Aida, A.Md.", "Tenaga Administrasi");

        train(dosen1);
        train(tendik1);
    }
    public static void train(Pegawai_05 pegawai) {
        pegawai.displayInfo();
        System.out.println("Mengenalkan lingkungan kampus");
        System.out.println("Menginfokan SOP/Juknis");

        if (pegawai instanceof Dosen_05) {
            System.out.println("Memberikan pelatihan pedagogik");
        }
    }
}
