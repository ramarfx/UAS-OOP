// INHERITANCE: VIP mewarisi semua method Penonton.
public class VIP extends Penonton {
    // STATIC FINAL: konstanta milik kelas, tidak bisa diubah.
    private static final double DISKON = 0.10;

    private final String fasilitas;

    public VIP(String nama, String noHP, String fasilitas) {
        super(nama, noHP); // SUPER: panggil constructor parent.
        this.fasilitas = fasilitas;
    }

    public String getFasilitas() {
        return fasilitas;
    }

    // OVERRIDING: isi method abstract diganti versi VIP.
    @Override
    public String getKategori() {
        return "VIP";
    }

    @Override
    public String getDetail() {
        return "Fasilitas  : " + fasilitas;
    }

    @Override
    public double hitungDiskon(double harga) {
        return harga * DISKON; // VIP dapat diskon 10%.
    }
}
