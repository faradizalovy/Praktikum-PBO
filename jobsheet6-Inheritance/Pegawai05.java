public class Pegawai05 {
    public String nip;
    public String nama;
    public double gaji;

    //public Pegawai05() {
    //  System.out.println("Objek dari class Pegawai05 dibuat");
    //}

    public Pegawai05(String nip, String nama, double gaji) { //construktor berparameter
    //Mendeklarasikan konstruktor Pegawai05 dengan tiga parameter, yaitu nip, nama, dan gaji. 
    //Konstruktor ini dijalankan saat objek dibuat dengan memberikan ketiga nilai tersebut.
        this.nip = nip; //Mengisi atribut nip milik objek dengan nilai parameter nip yang diterima konstruktor. Kata this merujuk pada objek yang sedang dibuat.
        this.nama = nama; //Mengisi atribut nama milik objek dengan nilai parameter nama yang diterima konstruktor.
        this.gaji = gaji; //Mengisi atribut gaji milik objek dengan nilai parameter gaji yang diterima konstruktor.
    }
    public String getInfo() { //Mendeklarasikan method getInfo() yang dapat diakses dari class lain. Method ini memiliki tipe pengembalian String, artinya hasilnya berupa teks berisi informasi pegawai.
        String info = "";
        info += "NIP      : " + nip + "\n";
        info += "Nama     : " + nama + "\n";
        info += "Gaji     : " + gaji + "\n";

        return info;
    }
}