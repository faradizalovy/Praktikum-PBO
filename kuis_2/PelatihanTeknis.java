public class PelatihanTeknis extends Pelatihan {
    private double nilaiPraktik;

    // Constructor tanpa parameter
    public PelatihanTeknis() {
        super();
        this.nilaiPraktik = 0;
    }

    // Constructor berparameter
    public PelatihanTeknis(String kodeProgram, String namaPeserta, int durasiJam, double nilaiPraktik) {
        super(kodeProgram, namaPeserta, durasiJam);
        this.nilaiPraktik = nilaiPraktik;

        if (nilaiPraktik < 0 || nilaiPraktik > 100) {
            this.dataValid = false;
        }
    }

    // Menghitung biaya pelatihan
    public double hitungBiaya() {
        return durasiJam * 50000;
    }

    public String tentukanStatus() {
        return tentukanStatus(nilaiPraktik);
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
        System.out.println("Jenis Pelatihan : Teknis");
        System.out.println("Nilai Praktik   : " + nilaiPraktik);
    }
}
