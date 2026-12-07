import java.util.Scanner; //Baris tersebut digunakan untuk mengimpor class Scanner, agar program dapat menerima input yang diberikan oleh pengguna
public class KalkulatorStruktural {//merupakan deklarasi class dengan nama KalkulatorStruktural
    public static void main(String[] args) { //merupakan method main() yang menjadi titik awal ketika program Java dijalankan.
        Scanner input = new Scanner(System.in); //Baris tersebut membuat objek Scanner dengan nama input. System.in digunakan sebagai sumber input 
        // yang berasal dari keyboard. Objek input kemudian digunakan untuk membaca angka dan operator yang dimasukkan oleh pengguna.

        // Input angka pertama
        System.out.print("Masukkan angka pertama: "); //digunakan untuk menampilkan pesan kepada pengguna agar memasukkan angka pertama
        double angka1 = input.nextDouble(); //digunakan untuk membaca angka pertama yang dimasukkan oleh pengguna dan menyimpannya ke dalam variabel 
        // angka1. Variabel tersebut menggunakan tipe data double agar dapat menerima bilangan bulat maupun bilangan desimal.

        // Input operator
        System.out.print("Masukkan operator (+, -, *, /): "); //Baris tersebut menampilkan pilihan operator yang dapat digunakan, yaitu +, -, *, dan
        char operator = input.next().charAt(0); //Baris tersebut digunakan untuk membaca input operator dari pengguna. Method input.next() membaca 
        // masukan berupa teks, sedangkan charAt(0) mengambil karakter pertama dari teks tersebut dan menyimpannya ke dalam variabel operator bertipe char.

        // Input angka kedua
        System.out.print("Masukkan angka kedua: "); //digunakan untuk menampilkan pesan agar pengguna memasukkan angka kedua
        double angka2 = input.nextDouble(); //membaca angka kedua dari input pengguna dan menyimpannya ke dalam variabel angka2 bertipe double. Variabel 
        // tersebut nantinya digunakan bersama angka1 dalam proses perhitungan.
        double hasil; //digunakan untuk mendeklarasikan variabel hasil yang nantinya digunakan untuk menyimpan nilai hasil dari operasi aritmatika yang dilakukan.

        // Menentukan operasi berdasarkan operator
        //Setelah seluruh input diterima, program menentukan jenis operasi berdasarkan operator yang dimasukkan menggunakan switch.
        switch (operator) { //digunakan untuk memilih proses yang akan dijalankan berdasarkan nilai yang terdapat pada variabel operator. Jika pengguna memasukkan +, 
        // program akan menjalankan proses penjumlahan. Jika memasukkan -, program menjalankan pengurangan, sedangkan * digunakan untuk perkalian dan / digunakan untuk pembagian.
            case '+': //Bagian tersebut dijalankan apabila pengguna memasukkan operator +. Baris hasil = tambah(angka1, angka2); digunakan untuk memanggil function tambah() dengan 
            // mengirimkan angka1 dan angka2 sebagai paramete
                hasil = tambah(angka1, angka2); //Hasil dari function tersebut kemudian disimpan ke dalam variabel hasil
                System.out.println("Hasil: " + angka1 + " " + operator + " " + angka2 + " = " + hasil); //System.out.println() digunakan untuk menampilkan hasil penjumlahan kepada 
                // pengguna
                break; //untuk menghentikan proses pada case tersebut sehingga program tidak melanjutkan ke case berikutnya

            case '-':// Bagian tersebut dijalankan ketika operator yang dimasukkan adalah -. 
                hasil = kurang(angka1, angka2); //Program memanggil function kurang() dengan angka1 dan angka2 sebagai parameter.
                System.out.println("Hasil: " + angka1 + " " + operator + " " + angka2 + " = " + hasil); //Function tersebut melakukan pengurangan dan mengembalikan hasilnya. 
                // Hasil tersebut kemudian disimpan pada variabel hasil dan ditampilkan kepada pengguna.
                break;

            case '*': //Bagian tersebut dijalankan ketika pengguna memilih operator *
                hasil = kali(angka1, angka2); //Program memanggil function kali() untuk mengalikan angka1 dengan angka2.
                System.out.println("Hasil: " + angka1 + " " + operator + " " + angka2 + " = " + hasil); //Nilai yang dikembalikan oleh function disimpan ke dalam variabel hasil, 
                // kemudian ditampilkan ke layar.
                break;

            case '/': //Bagian tersebut dijalankan ketika operator yang dimasukkan adalah 
                if (angka2 != 0) { //Sebelum melakukan pembagian, program memeriksa kondisi angka2 != 0 untuk memastikan angka kedua bukan nol. Jika angka kedua tidak sama dengan nol, 
                // program memanggil function bagi() dan menampilkan hasil pembagian
                    hasil = bagi(angka1, angka2);
                    System.out.println("Hasil: " + angka1 + " " + operator + " " + angka2 + " = " + hasil);
                 } else {
                    System.out.println("Error: angka kedua tidak boleh 0."); //Namun, jika angka kedua bernilai nol, program tidak melakukan pembagian dan menampilkan pesan 
                    // kesalahan bahwa angka kedua tidak boleh bernilai 0.
                }
                break;

            default:
                System.out.println("Operator tidak valid."); //Bagian tersebut akan dijalankan apabila operator yang dimasukkan bukan +, -, *, atau /. Program kemudian 
                // menampilkan pesan bahwa operator yang dimasukkan tidak valid.
        }

        input.close(); //digunakan untuk menutup Scanner setelah tidak digunakan lagi.
    }

    // Function penjumlahan
    //Function tambah() digunakan untuk melakukan operasi penjumlahan. Function tersebut memiliki dua parameter bertipe double, yaitu angka1 dan angka2. Tipe data double digunakan 
    // sebagai nilai balik karena hasil perhitungan dapat berupa bilangan desimal. Perintah return angka1 + angka2 menjumlahkan kedua angka tersebut dan mengembalikan hasilnya 
    // kepada bagian program yang memanggil function.
    public static double tambah(double angka1, double angka2) {
        return angka1 + angka2;
    }

    // Function pengurangan
    //Function kurang() digunakan untuk melakukan operasi pengurangan antara angka1 dan angka2. Kedua angka dikirim sebagai parameter, kemudian perintah return angka1 - angka2 
    // melakukan proses pengurangan dan mengembalikan hasil perhitungannya.
    public static double kurang(double angka1, double angka2) {
        return angka1 - angka2;
    }
    // Function perkalian
    //Function kali() digunakan untuk melakukan operasi perkalian. Function menerima angka1 dan angka2 sebagai parameter, kemudian mengalikan kedua nilai tersebut menggunakan 
    // operator *. Hasil perkalian dikembalikan menggunakan perintah return.
    public static double kali(double angka1, double angka2) {
        return angka1 * angka2;
    }
    // Function pembagian
    //Function bagi() digunakan untuk melakukan operasi pembagian antara angka1 dan angka2. Kedua angka dikirim sebagai parameter, kemudian operator / digunakan untuk melakukan 
    // pembagian. Hasil pembagian kemudian dikembalikan menggunakan return.
    public static double bagi(double angka1, double angka2) {
        return angka1 / angka2;
    }
}