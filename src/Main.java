import java.util.List;
import java.util.Scanner;

// SRP: Main berfokus pada interaksi pengguna (menu, input, dan output).
public class Main {
    public static void main(String[] args) {
        TiketRepository repository = new InMemoryTiketRepository();
        TiketService service = new TiketService(repository);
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
                case "1" -> service.tambahTiket(buatTiket(sc));
                case "2" -> tampilkanSemua(service.getSemuaTiket());
                case "3" -> ubahStatus(sc, service, true);
                case "4" -> ubahStatus(sc, service, false);
                case "5" -> System.out.printf("Total pendapatan: Rp%.0f%n", service.hitungTotalPendapatan());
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
            if (jenis.equals("1") || jenis.equals("2")) break;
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
            if (!teks.isEmpty()) return teks;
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
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka yang valid!");
            }
        }
    }

    private static void tampilkanSemua(List<Tiket> daftarTiket) {
        if (daftarTiket.isEmpty()) {
            System.out.println("Belum ada tiket.");
            return;
        }
        for (Tiket tiket : daftarTiket) {
            tiket.tampilkanInfo();
            System.out.println();
        }
    }

    private static void ubahStatus(Scanner sc, TiketService service, boolean bayar) {
        System.out.print("Kode tiket : ");
        String kode = sc.nextLine().trim();
        try {
            if (bayar) {
                service.bayarTiket(kode);
            } else {
                service.batalkanTiket(kode);
            }
            Tiket tiket = service.cariTiket(kode);
            System.out.println("Status " + tiket.getKodeTiket() + " sekarang: " + tiket.getStatus().getLabel());
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }
}
