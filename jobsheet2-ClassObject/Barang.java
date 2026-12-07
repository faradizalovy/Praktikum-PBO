public class Barang {
    //Attribute berikut digunakan untuk menyimpan informasi dari sebuah barang.
    public String kode;
    public String nama;
    public double hargaKotor;
    public double diskon;

    public double getHargaBersih() { //Method ini digunakan untuk menghitung harga bersih barang dengan rumus:
        //harga kotor dikurangi diskon dikali harga kotor.
        return hargaKotor - diskon * hargaKotor;
    }
    public void displayInfo() { //method displayInfo() yang digunakan untuk menampilkan seluruh informasi barang, termasuk harga bersih.
        System.out.println("Kode        : " + kode);
        System.out.println("Nama        : " + nama);
        System.out.println("Harga Kotor : " + hargaKotor);
        System.out.println("Diskon      : " + diskon);
        System.out.println("Harga Bersih: " + getHargaBersih());
    }
}

//Jadi, kalau harga kotor sebuah barang adalah Rp3.500 dan diskonnya 10%, maka harga bersihnya adalah Rp3.150.