import java.util.Scanner;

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
        System.out.println("Harga Tiket : Rp " + hitungHargaTiket());
    }
}

class PenumpangReguler extends Penumpang {
    public PenumpangReguler(String nama, String noTiket) {
        super(nama, noTiket);
    }
}

class PenumpangVIP extends Penumpang {
    public PenumpangVIP(String nama, String noTiket) {
        super(nama, noTiket);
    }
}

class InputPenumpang {
    protected Scanner input = new Scanner(System.in);
}