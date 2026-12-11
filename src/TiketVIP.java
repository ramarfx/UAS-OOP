// INHERITANCE: tiket VIP punya aturan harga sendiri.
public class TiketVIP extends Tiket {
    // STATIC FINAL: konstanta milik kelas, tidak bisa diubah.
    private static final double BIAYA_LAYANAN = 100000;

    public TiketVIP(String kodeTiket, VIP penonton, double hargaDasar) {
        super(kodeTiket, penonton, hargaDasar);
    }

    @Override
    public String getJenisTiket() {
        return "VIP";
    }

    @Override
    public double hitungHarga() {
        return hargaSetelahDiskon() + BIAYA_LAYANAN;
    }
}
