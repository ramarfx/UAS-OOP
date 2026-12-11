// ABSTRACT CLASS: parent kedua. Tidak ada objek "tiket" umum, harus tiket konkret.
public abstract class Tiket {
    // STATIC FIELD: milik kelas, dihitung bersama semua objek tiket.
    private static int jumlahTiket = 0;

    private final String kodeTiket;
    // COMPOSITION (has-a): tiket punya penonton, bukan mewarisi penonton.
    private final Penonton penonton;
    private final double hargaDasar;
    // ENUM: status berubah lewat method bayar()/batalkan(), bukan di-set langsung.
    private StatusTiket status = StatusTiket.BELUM_DIBAYAR;

    public Tiket(String kodeTiket, Penonton penonton, double hargaDasar) {
        // EXCEPTION: tolak data tidak valid sebelum objek jadi.
        if (hargaDasar < 0) {
            throw new IllegalArgumentException("Harga tidak boleh negatif!");
        }
        this.kodeTiket = kodeTiket;
        this.penonton = penonton;
        this.hargaDasar = hargaDasar;
        jumlahTiket++; // STATIC FIELD: naik untuk semua objek.
    }

    public String getKodeTiket() {
        return kodeTiket;
    }

    public StatusTiket getStatus() {
        return status;
    }

    // ENUM: tiket hanya boleh pindah status lewat aturan di bawah.
    public void bayar() {
        if (status != StatusTiket.BELUM_DIBAYAR) {
            throw new IllegalStateException("Tiket " + kodeTiket + " tidak bisa dibayar (status: " + status.getLabel() + ").");
        }
        status = StatusTiket.LUNAS;
    }

    public void batalkan() {
        if (status != StatusTiket.BELUM_DIBAYAR) {
            throw new IllegalStateException("Tiket " + kodeTiket + " tidak bisa dibatalkan (status: " + status.getLabel() + ").");
        }
        status = StatusTiket.DIBATALKAN;
    }

    // STATIC METHOD: dipanggil lewat nama kelas, bukan nama objek.
    public static int getJumlahTiket() {
        return jumlahTiket;
    }

    // ABSTRACT METHOD: cara hitung harga beda per jenis tiket.
    public abstract String getJenisTiket();

    public abstract double hitungHarga();

    // PROTECTED: hanya bisa dipakai class ini dan subclass-nya.
    protected double hargaSetelahDiskon() {
        // POLIMORFISME: yang jalan adalah hitungDiskon() milik objek penonton aslinya.
        return hargaDasar - penonton.hitungDiskon(hargaDasar);
    }

    public void tampilkanInfo() {
        System.out.println("Kode Tiket : " + kodeTiket);
        System.out.println("Jenis      : " + getJenisTiket());
        System.out.println("Status     : " + status.getLabel());
        System.out.println("Nama       : " + penonton.getNama());
        System.out.println("No HP      : " + penonton.getNoHP());
        System.out.println(penonton.getDetail());
        System.out.printf("Harga      : Rp%.0f%n", hitungHarga());
    }
}
