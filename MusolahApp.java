// Class utama
public class MusolahApp {
    public static void main(String[] args) {
        // Membuat objek Musolah
        Musolah musolah = new Musolah(
            new Sajadah(10, "Hijau"),
            new Karpet(2, "Merah"),
            new Lampu(4, "Putih")
        );

        // Menampilkan info musolah
        musolah.infoMusolah();

        // Menampilkan fungsi masing-masing
        musolah.sajadah.tempatSholat();
        musolah.karpet.lantaiEmpuk();
        musolah.lampu.penerangan();
    }
}

// ================= CLASS RUANG =================
class Musolah {
    Sajadah sajadah;
    Karpet karpet;
    Lampu lampu;

    Musolah(Sajadah sajadah, Karpet karpet, Lampu lampu) {
        this.sajadah = sajadah;
        this.karpet = karpet;
        this.lampu = lampu;
    }

    void infoMusolah() {
        System.out.println("=== Informasi Musolah ===");
        sajadah.info();
        karpet.info();
        lampu.info();
        System.out.println();
    }
}

// ================= CLASS ATRIBUT =================
class Sajadah {
    int jumlah;
    String warna;

    Sajadah(int jumlah, String warna) {
        this.jumlah = jumlah;
        this.warna = warna;
    }
    void info() {
        System.out.println("Sajadah: " + jumlah + " buah, warna " + warna);
    }
    void tempatSholat() {
        System.out.println("Sajadah digunakan untuk alas sholat.");
    }
}

class Karpet {
    int jumlah;
    String warna;

    Karpet(int jumlah, String warna) {
        this.jumlah = jumlah;
        this.warna = warna;
    }
    void info() {
        System.out.println("Karpet: " + jumlah + " lembar, warna " + warna);
    }
    void lantaiEmpuk() {
        System.out.println("Karpet membuat lantai lebih empuk dan nyaman.");
    }
}

class Lampu {
    int jumlah;
    String warna;

    Lampu(int jumlah, String warna) {
        this.jumlah = jumlah;
        this.warna = warna;
    }
    void info() {
        System.out.println("Lampu: " + jumlah + " buah, warna " + warna);
    }
    void penerangan() {
        System.out.println("Lampu sebagai penerangan musolah.");
    }
}
