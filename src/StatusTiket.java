// ENUM: status tiket hanya boleh salah satu dari daftar tetap ini.
public enum StatusTiket {
    BELUM_DIBAYAR("Belum dibayar"),
    LUNAS("Lunas"),
    DIBATALKAN("Dibatalkan");

    private final String label;

    StatusTiket(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
