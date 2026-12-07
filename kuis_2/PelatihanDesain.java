
public class PelatihanDesain extends Pelatihan {
    private double nilaiPortofolio;

    // Constructor tanpa parameter
    public PelatihanDesain() {
        super();
        this.nilaiPortofolio = 0;
    }

    // Constructor berparameter
    public PelatihanDesain(String kodeProgram, String namaPeserta, int durasiJam, double nilaiPortofolio) {
        super(kodeProgram, namaPeserta, durasiJam);
        this.nilaiPortofolio = nilaiPortofolio;

        if (nilaiPortofolio < 0 || nilaiPortofolio > 100) {
            this.dataValid = false;
        }
    }

    // Menghitung biaya pelatihan
    public double hitungBiaya() {
        return durasiJam * 40000;
    }

    // Method overloading tanpa parameter
    public String tentukanStatus() {
        return tentukanStatus(nilaiPortofolio);
    }

    // Method overloading dengan parameter
    public String tentukanStatus(double nilaiBaru) {
        if (nilaiBaru < 0 || nilaiBaru > 100) {
            return "NILAI TIDAK VALID";
        } else if (nilaiBaru >= 70) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    // Overriding method tampilkanDataPeserta()
    public void tampilkanDataPeserta() {
        super.tampilkanDataPeserta();
        System.out.println("Jenis Pelatihan : Desain");
        System.out.println("Nilai Portofolio: " + nilaiPortofolio);
    }
}
