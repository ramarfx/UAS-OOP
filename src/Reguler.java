// INHERITANCE: Reguler juga anak Penonton, tapi perilakunya beda.
public class Reguler extends Penonton {
    private final String zona;

    public Reguler(String nama, String noHP, String zona) {
        super(nama, noHP);
        this.zona = zona;
    }

    public String getZona() {
        return zona;
    }

    @Override
    public String getKategori() {
        return "Reguler";
    }

    @Override
    public String getDetail() {
        return "Zona       : " + zona;
    }

    @Override
    public double hitungDiskon(double harga) {
        return 0; // Reguler tidak dapat diskon.
    }
}
