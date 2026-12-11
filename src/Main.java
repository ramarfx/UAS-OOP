import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // GENERICS: List hanya boleh diisi Tiket (dan subclass-nya).
        // POLIMORFISME: variabel bertipe parent, isi objek anak (TiketVIP / TiketReguler).
        List<Tiket> daftarTiket = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        boolean jalan = true;
        while (jalan) {
            System.out.println("\n=== PEMESANAN TIKET ===");
            System.out.println("1. Tambah Tiket");
            System.out.println("2. Lihat Semua Tiket");
            System.out.println("3. Bayar Tiket");
            System.out.println("4. Batalkan Tiket");
            System.out.println("5. Total Pendapatan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            switch (sc.nextLine().trim()) {
                case "1" -> daftarTiket.add(buatTiket(sc));
                case "2" -> tampilkanSemua(daftarTiket);
                case "3" -> ubahStatus(sc, daftarTiket, true);
                case "4" -> ubahStatus(sc, daftarTiket, false);
                case "5" -> System.out.printf("Total pendapatan: Rp%.0f%n", totalPendapatan(daftarTiket));
                case "0" -> jalan = false;
                default -> System.out.println("Menu tidak dikenal.");
            }
        }
        System.out.println("Total tiket dibuat: " + Tiket.getJumlahTiket());
        sc.close();
    }

    private static Tiket buatTiket(Scanner sc) {
        String jenis;
        while (true) {
            System.out.print("Jenis tiket (1. VIP / 2. Reguler): ");
            jenis = sc.nextLine().trim();
            if (jenis.equals("1") || jenis.equals("2")) {
                break;
            }
            System.out.println("Pilihan tidak valid! Masukkan 1 untuk VIP atau 2 untuk Reguler.");
        }

        String nama = bacaTeks(sc, "Nama penonton : ");
        String noHP = bacaTeks(sc, "No HP         : ");

        String kode = String.format("T%03d", Tiket.getJumlahTiket() + 1);
        double harga = bacaHarga(sc);

        if (jenis.equals("1")) {
            String fasilitas = bacaTeks(sc, "Fasilitas VIP : ");
            return new TiketVIP(kode, new VIP(nama, noHP, fasilitas), harga);
        }
        String zona = bacaTeks(sc, "Zona reguler  : ");
        return new TiketReguler(kode, new Reguler(nama, noHP, zona), harga);
    }

    private static String bacaTeks(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String teks = sc.nextLine().trim();
            if (!teks.isEmpty()) {
                return teks;
            }
            System.out.println("Tidak boleh kosong, isi dulu ya!");
        }
    }

    private static double bacaHarga(Scanner sc) {
        while (true) {
            System.out.print("Harga dasar   : ");
            try {
                double harga = Double.parseDouble(sc.nextLine().trim());
                if (harga < 0) {
                    System.out.println("Harga tidak boleh negatif!");
                    continue;
                }
                return harga;
            } catch (NumberFormatException e) { // EXCEPTION HANDLING: input bukan angka.
                System.out.println("Masukkan angka yang valid!");
            }
        }
    }

    private static void tampilkanSemua(List<Tiket> daftarTiket) {
        if (daftarTiket.isEmpty()) {
            System.out.println("Belum ada tiket.");
            return;
        }
        // POLIMORFISME: satu perulangan, method yang jalan menyesuaikan objek aslinya.
        for (Tiket tiket : daftarTiket) {
            tiket.tampilkanInfo();
            System.out.println();
        }
    }

    private static void ubahStatus(Scanner sc, List<Tiket> daftarTiket, boolean bayar) {
        System.out.print("Kode tiket : ");
        Tiket tiket = cariTiket(daftarTiket, sc.nextLine().trim());
        if (tiket == null) {
            System.out.println("Tiket tidak ditemukan.");
            return;
        }
        try {
            if (bayar) {
                tiket.bayar();
            } else {
                tiket.batalkan();
            }
            System.out.println("Status " + tiket.getKodeTiket() + " sekarang: " + tiket.getStatus().getLabel());
        } catch (IllegalStateException e) { // EXCEPTION: status tidak sah ditolak class Tiket.
            System.out.println(e.getMessage());
        }
    }

    private static Tiket cariTiket(List<Tiket> daftarTiket, String kodeTiket) {
        for (Tiket tiket : daftarTiket) {
            if (tiket.getKodeTiket().equalsIgnoreCase(kodeTiket)) {
                return tiket;
            }
        }
        return null;
    }

    private static double totalPendapatan(List<Tiket> daftarTiket) {
        double total = 0;
        for (Tiket tiket : daftarTiket) {
            // ENUM: pembandingan konstanta pakai == , bukan equals().
            if (tiket.getStatus() == StatusTiket.LUNAS) {
                total += tiket.hitungHarga(); // POLIMORFISME: hitungHarga() versi tiap subclass.
            }
        }
        return total;
    }
}
