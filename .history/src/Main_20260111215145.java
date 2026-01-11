import java.util.Scanner;
import java.util.ArrayList;

// Terapkan Abstraksi pada class Penumpang
abstract class Penumpang {
    protected String nama;
    protected String noTiket;

    public Penumpang(String nama, String noTiket) {
        this.nama = nama;
        this.noTiket = noTiket;
    }

    // Terapkan Overriding pada method hitungHargaTiket() di subclass
    public abstract double hitungHargaTiket();

    public void tampilkanData() {
        System.out.println("Nama         : " + nama);
        System.out.println("No Tiket     : " + noTiket);
        System.out.println("Harga Tiket  : Rp " + hitungHargaTiket());
    }

    // Terapkan Overloading pada method tampilkanData()
    public void tampilkanData(String kategori) {
        System.out.println("=== DATA PENUMPANG " + kategori.toUpperCase() + " ===");
        tampilkanData();
        System.out.println("------------------------------");
    }
}

class PenumpangReguler extends Penumpang {
    public PenumpangReguler(String nama, String noTiket) {
        super(nama, noTiket);
    }

    @Override
    public double hitungHargaTiket() { 
        return 50000; 
    }
}

class PenumpangVIP extends Penumpang {
    public PenumpangVIP(String nama, String noTiket) {
        super(nama, noTiket);
    }

    @Override
    public double hitungHargaTiket() { 
        return 100000; 
    }
}

// Gunakan Scanner untuk menerima input data penumpang
class InputPenumpang {
    protected Scanner input = new Scanner(System.in);
}

// Buat class Main sendiri untuk mengelola input dan menampilkan data
public class Main extends InputPenumpang {
    private ArrayList<Penumpang> daftarPenumpang = new ArrayList<>();

    public static void main(String[] args) {
        Main app = new Main();
        app.menuUtama();
    }

    public void menuUtama() {
        int menu;
        do {
            System.out.println("\n--- SISTEM INPUT PENUMPANG ---");
            System.out.println("1. Tambah Data Penumpang");
            System.out.println("2. Tampilkan Semua Data");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            menu = input.nextInt();
            input.nextLine();

            if (menu == 1) {
                tambahData();
            } else if (menu == 2) {
                tampilkanDataPenumpang();
            }
        } while (menu != 3);
    }

    private void tambahData() {
        // Mengambil input pengguna
        System.out.print("Pilih Jenis (1. Reguler / 2. VIP): ");
        int jenis = input.nextInt(); 
        input.nextLine();
        System.out.print("Nama: "); 
        String n = input.nextLine();
        System.out.print("Nomor Tiket: "); 
        String t = input.nextLine();

        // Membuat objek Penumpang dan membedakan tipe kategori
        if (jenis == 1) {
            daftarPenumpang.add(new PenumpangReguler(n, t));
        } else if (jenis == 2) {
            daftarPenumpang.add(new PenumpangVIP(n, t));
        } else {
            System.out.println("Pilihan tidak valid!");
        }
    }

    private void tampilkanDataPenumpang() {
        System.out.println("\nHASIL DATA PENUMPANG:");
        for (Penumpang p : daftarPenumpang) {
            // Program membedakan penumpang Reguler dan VIP
            String kat = (p instanceof PenumpangVIP) ? "VIP" : "Reguler";
            p.tampilkanData(kat);
        }
    }
}