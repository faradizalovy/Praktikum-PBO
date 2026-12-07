public class SmartFridge extends Kulkas implements Audible {
    private int tipe;
    private int volume;

    public SmartFridge(int tipe, int volume, int jumlahPintu, double harga, String warna, String merk) {
        super(jumlahPintu, harga, warna, merk);
        this.tipe = tipe;
        this.volume = volume;
    }
    public int getTipe() {
        return tipe;
    }
    public void setTipe(int tipe) {
        this.tipe = tipe;
    }
    public int getVolume() {
        return volume;
    }
    public void setVolume(int volume) {
        this.volume = volume;
    }
    public String getInfo() {
        return "=== INFORMASI SMART FRIDGE ===\n" + super.getInfo() + "\nTipe: " + tipe + "\nVolume: " + volume;
    }
    @Override
    public void naikkanVolume(int increment) {
        volume += increment;
    }
    @Override
    public void turunkanVolume(int decrement) {
        volume -= decrement;
    }
}
