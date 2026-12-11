// INHERITANCE: VIP mewarisi semua method Penonton.
public class VIP extends Penonton {
    private final String fasilitas;

    public VIP(String nama, String noHP, String fasilitas) {
        super(nama, noHP); // SUPER: panggil constructor parent.
        this.fasilitas = fasilitas;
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
        return harga * 0.10; // VIP dapat diskon 10%.
    }
}
