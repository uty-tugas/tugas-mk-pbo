import java.util.Scanner;

// POIN 1: Abstraksi pada class Penumpang 
abstract class Penumpang {
    protected String nama;
    protected String noTiket;

    public Penumpang(String nama, String noTiket) {
        this.nama = nama;
        this.noTiket = noTiket;
    }

    // Method abstrak yang wajib di-override oleh kelas anak 
    public abstract double hitungHargaTiket();

    // Method original tanpa parameter
    public void tampilkanData() {
        System.out.println("Nama         : " + nama);
        System.out.println("No Tiket     : " + noTiket);
        System.out.println("Harga Tiket  : Rp " + hitungHargaTiket());
    }

    // POIN 2: Overloading pada method tampilkanData() 
    // Menambahkan parameter String untuk membedakan signature method
    public void tampilkanData(String kategori) {
        System.out.println("=== DATA PENUMPANG " + kategori.toUpperCase() + " ===");
        tampilkanData(); // Memanggil method original
        System.out.println("------------------------------");
    }
}

class PenumpangReguler extends Penumpang {
    public PenumpangReguler(String nama, String noTiket) {
        super(nama, noTiket);
    }

    // POIN 3: Overriding method hitungHargaTiket() 
    @Override
    public double hitungHargaTiket() {
        return 50000; // Harga flat untuk reguler
    }
}

class PenumpangVIP extends Penumpang {
    public PenumpangVIP(String nama, String noTiket) {
        super(nama, noTiket);
    }

    // POIN 3: Overriding method hitungHargaTiket() 
    @Override
    public double hitungHargaTiket() {
        return 100000; // Harga lebih mahal untuk VIP
    }
}

// Kelas pembantu untuk Scanner [cite: 7]
class InputPenumpang {
    protected Scanner input = new Scanner(System.in);
}

// POIN 4: Membuat class Main sendiri [cite: 8]
public class Main extends InputPenumpang {
    public static void main(String[] args) {
        Main app = new Main();
        app.jalankanProgram();
    }

    public void jalankanProgram() {
        // POIN 5: Mengambil input pengguna [cite: 9]
        System.out.println("Pilih Jenis Penumpang:");
        System.out.println("1. Reguler");
        System.out.println("2. VIP");
        System.out.print("Masukkan pilihan (1/2): ");
        int pilihan = input.nextInt();
        input.nextLine(); // Membersihkan buffer

        System.out.print("Masukkan Nama     : ");
        String nama = input.nextLine();
        System.out.print("Masukkan No Tiket : ");
        String noTiket = input.nextLine();

        // POIN 6: Membuat objek Penumpang dengan Polimorfisme [cite: 10, 12]
        Penumpang p; 

        if (pilihan == 1) {
            p = new PenumpangReguler(nama, noTiket);
            // POIN 7: Menampilkan data (Memanggil method Overloading) [cite: 11]
            p.tampilkanData("Reguler");
        } else if (pilihan == 2) {
            p = new PenumpangVIP(nama, noTiket);
            // POIN 7: Menampilkan data (Memanggil method Overloading) [cite: 11]
            p.tampilkanData("VIP");
        } else {
            System.out.println("Pilihan tidak valid!");
        }
    }
}