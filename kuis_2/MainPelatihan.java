public class MainPelatihan {
    public static void main(String[] args) {
        // Membuat object PelatihanTeknis
        PelatihanTeknis teknis = new PelatihanTeknis("PT001", "Andi", 10, 80);
        // Membuat object PelatihanDesain
        PelatihanDesain desain = new PelatihanDesain("PD001", "Budi", 8, 65);

        // Menyimpan object ke dalam array Pelatihan
        Pelatihan[] daftarPelatihan = {teknis, desain};

        System.out.println("===== SISTEM PENGELOLAAN PELATIHAN =====");

        // Menampilkan data peserta
        for (Pelatihan p : daftarPelatihan) {
            if (p.cekDataValid()) {
                System.out.println("\n----------------------------------");
                p.tampilkanDataPeserta();

                System.out.println("Biaya Pelatihan: Rp" + p.hitungBiaya());
                System.out.println("Status Kelulusan: " + p.tentukanStatus());
            } else {
                System.out.println("Data peserta tidak valid!");
            }
        }

        // Pengujian method overloading
        System.out.println("===== PENGUJIAN METHOD OVERLOADING =====");
        System.out.println("Status Teknis dengan nilai baru 90: " + teknis.tentukanStatus(90));
        System.out.println("Status Desain dengan nilai baru 75: " + desain.tentukanStatus(75));

        // Pengujian input tidak valid
        System.out.println("===== PENGUJIAN INPUT INVALID =====");

        // Pengujian nilai -5
        PelatihanTeknis uji1 = new PelatihanTeknis("PT002", "Citra", 10, -5);

        if (uji1.cekDataValid()) {
            System.out.println("Nilai -5 diterima.");
        } else {
            System.out.println("Nilai -5 ditolak karena tidak sesuai!");
        }

        // Pengujian nilai 120
        PelatihanDesain uji2 = new PelatihanDesain("PD002", "Dina", 8, 120);

        if (uji2.cekDataValid()) {
            System.out.println("Nilai 120 diterima.");
        } else {
            System.out.println("Nilai 120 ditolak karena tidak sesuai!");
        }

        // Pengujian durasi 0
        PelatihanTeknis uji3 = new PelatihanTeknis("PT003", "Eka", 0, 80);

        if (uji3.cekDataValid()) {
            System.out.println("Durasi 0 diterima.");
        } else {
            System.out.println("Durasi 0 ditolak karena harus lebih dari 0 jam!");
        }
    }
}
