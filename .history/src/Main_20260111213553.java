import java.util.Scanner;
import java.util.ArrayList;

// Terapkan Abstraksi [cite: 4]
abstract class Penumpang {
    protected String nama;
    protected String noTiket;

    public Penumpang(String nama, String noTiket) {
        this.nama = nama;
        this.noTiket = noTiket;
    }

    // Terapkan Overriding di subclass nanti [cite: 5]
    public abstract double hitungHargaTiket();

    public void tampilkanData() {
        System.out.println("Nama         : " + nama);
        System.out.println("No Tiket     : " + noTiket);
        System.out.println("Harga Tiket  : Rp " + hitungHargaTiket());
    }

    // Terapkan Overloading [cite: 6]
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
    public double hitungHargaTiket() { return 50000; }
}

class PenumpangVIP extends Penumpang {
    public PenumpangVIP(String nama, String noTiket) {
        super(nama, noTiket);
    }

    @Override
    public double hitungHargaTiket() { return 100000; }
}

class InputPenumpang {
    protected Scanner input = new Scanner(System.in); // Gunakan Scanner [cite: 7]
}

// Buat class Main sendiri 
public class Main extends InputPenumpang {
    private ArrayList<Penumpang> list = new ArrayList<>();

    public static void main(String[] args) {
        Main app = new Main();
        app.jalan();
    }

    public void jalan() {
        int menu;
        do {
            System.out.println("\n1. Tambah Penumpang");
            System.out.println("2. Lihat Semua Daftar");
            System.out.println("3. Keluar");
            System.out.print("Pilih: ");
            menu = input.nextInt();
            input.nextLine();

            if (menu == 1) {
                System.out.print("Pilih (1. Reguler / 2. VIP): ");
                int pil = input.nextInt(); input.nextLine();
                System.out.print("Nama: "); String n = input.nextLine();
                System.out.print("Tiket: "); String t = input.nextLine();

                if (pil == 1) list.add(new PenumpangReguler(n, t));
                else list.add(new PenumpangVIP(n, t));
            } else if (menu == 2) {
                for (Penumpang p : list) {
                    // Membedakan tipe objek 
                    String kat = (p instanceof PenumpangVIP) ? "VIP" : "Reguler";
                    p.tampilkanData(kat);
                }
            }
        } while (menu != 3);
    }
}