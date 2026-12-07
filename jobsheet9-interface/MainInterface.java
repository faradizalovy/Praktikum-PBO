public class MainInterface {
    public static void main(String[] args) {

        Kipas kipas = new Kipas("Kipas Berdiri", 350000, "Putih", "Miyako");
        TV tv = new TV("LED", 20, 2500000, "Hitam", "Samsung");
        Kulkas kulkas = new Kulkas(2, 3200000, "Silver", "Sharp");
        SmartFridge smartFridge = new SmartFridge(1, 30, 2, 6500000, "Silver", "Samsung");

        // Menampilkan informasi setiap objek
        System.out.println(kipas.getInfo());
        System.out.println("\n" + tv.getInfo());
        System.out.println("\n" + kulkas.getInfo());
        System.out.println("\n" + smartFridge.getInfo());

        // Pengujian interface Audible
        System.out.println("\n=== PENGUJIAN INTERFACE AUDIBLE ===");
        System.out.println("\nVolume TV sebelum dinaikkan: " + tv.getVolume());
        tv.naikkanVolume(5);
        System.out.println("Volume TV setelah dinaikkan: " + tv.getVolume());

        tv.turunkanVolume(3);
        System.out.println("Volume TV setelah diturunkan: " + tv.getVolume());

        System.out.println("\nVolume SmartFridge sebelum dinaikkan: " + smartFridge.getVolume());
        smartFridge.naikkanVolume(10);
        System.out.println("Volume SmartFridge setelah dinaikkan: " + smartFridge.getVolume());

        smartFridge.turunkanVolume(5);
        System.out.println("Volume SmartFridge setelah diturunkan: " + smartFridge.getVolume());
    }
}
