// INHERITANCE: tiket reguler adalah turunan Tiket.
public class TiketReguler extends Tiket {
    public TiketReguler(String kodeTiket, Reguler penonton, double hargaDasar) {
        super(kodeTiket, penonton, hargaDasar);
    }

    @Override
    public String getJenisTiket() {
        return "Reguler";
    }

    @Override
    public double hitungHarga() {
        return hargaSetelahDiskon();
    }
}
