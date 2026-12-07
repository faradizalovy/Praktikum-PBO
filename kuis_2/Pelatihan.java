public abstract class Pelatihan {
    protected String kodeProgram;
    protected String namaPeserta;
    protected int durasiJam;
    protected boolean dataValid;

    // Constructor tanpa parameter
    public Pelatihan() { //tidak menerima parameter, atribut diisi dengan nilai bawaan
        this.kodeProgram = "Belum diisi";
        this.namaPeserta = "Belum diisi";
        this.durasiJam = 1;
        this.dataValid = true;
    }

    // Constructor berparameter
    public Pelatihan(String kodeProgram, String namaPeserta, int durasiJam) {
        this.kodeProgram = kodeProgram;
        this.namaPeserta = namaPeserta;
        this.durasiJam = durasiJam;

        if (durasiJam > 0) {
            this.dataValid = true;
        } else {
            this.dataValid = false;
        }
    }

    // Concrete method
    public void tampilkanDataPeserta() {
        System.out.println("Kode Program  : " + kodeProgram);
        System.out.println("Nama Peserta  : " + namaPeserta);
        System.out.println("Durasi        : " + durasiJam + " jam");
    }

    // Method untuk memeriksa validitas data
    public boolean cekDataValid() {
        return dataValid;
    }

    // Abstract method
    public abstract double hitungBiaya();
    public abstract String tentukanStatus();
}
