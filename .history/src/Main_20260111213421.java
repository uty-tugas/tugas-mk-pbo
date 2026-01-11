import java.util.Scanner;
import java.util.ArrayList; // Library untuk menyimpan list objek

abstract class Penumpang {
    protected String nama;
    protected String noTiket;

    public Penumpang(String nama, String noTiket) {
        this.nama = nama;
        this.noTiket = noTiket;
    }

    public abstract double hitungHargaTiket();

    public void tampilkanData() {
        System.out.println("Nama         : " + nama);
        System.out.println("No Tiket     : " + noTiket);
        System.out.println("Harga Tiket  : Rp " + hitungHargaTiket());
    }

    // Overloading: Menampilkan data dengan label kategori [cite: 6]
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
        return 50000; // Overriding harga [cite: 5]
    }
}

class PenumpangVIP extends Penumpang {
    public PenumpangVIP(String nama, String noTiket) {
        super(nama, noTiket);
    }

    @Override
    public double hitungHargaTiket() {
        return 100000; // Overriding harga [cite: 5]
    }
}

class InputPenumpang {
    protected Scanner input = new Scanner(System.in);
}

public class Main extends InputPenumpang {
    // Array untuk menyimpan semua objek penumpang 
    private ArrayList<Penumpang> daftarPenumpang = new ArrayList<>();

    public static void main(String[] args) {
        Main app = new Main();
        app.menuUtama();
    }

    public void menuUtama() {
        int menu;
        do {
            System.out.println("\n=== SISTEM TIKET PESAWAT ===");
            System.out.println("1. Tambah Penumpang");
            System.out.println("2. Tampilkan Semua Penumpang (Urut)");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            menu = input.nextInt();
            input.nextLine(); 

            if (menu == 1) inputData();
            else if (menu == 2) tampilkanSemua();
        } while (menu != 3);
    }

    public void inputData() {
        System.out.println("\nPilih Jenis Penumpang: (1. Reguler, 2. VIP)");
        int pilihan = input.nextInt();
        input.nextLine();

        System.out.print("Nama     : ");
        String nama = input.nextLine();
        System.out.print("No Tiket : ");
        String noTiket = input.nextLine();

        // Polimorfisme: menyimpan objek anak ke dalam list tipe induk 
        if (pilihan == 1) {
            daftarPenumpang.add(new PenumpangReguler(nama, noTiket));
        } else {
            daftarPenumpang.add(new PenumpangVIP(nama, noTiket));
        }
        System.out.println("Data berhasil disimpan!");
    }

    public void tampilkanSemua() {
        System.out.println("\n======= DAFTAR SELURUH PENUMPANG =======");
        
        // Menampilkan Reguler dulu
        System.out.println(">> KATEGORI REGULER:");
        for (Penumpang p : daftarPenumpang) {
            if (p instanceof PenumpangReguler) {
                p.tampilkanData();
                System.out.println("---");
            }
        }

        // Menampilkan VIP kemudian
        System.out.println("\n>> KATEGORI VIP:");
        for (Penumpang p : daftarPenumpang) {
            if (p instanceof PenumpangVIP) {
                p.tampilkanData();
                System.out.println("---");
            }
        }
    }
}