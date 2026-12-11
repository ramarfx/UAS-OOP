// ABSTRACT CLASS: parent yang tidak bisa di-new langsung. Memakai interface lewat "implements".
public abstract class Penonton implements Promo {
    // ENCAPSULATION: field private, akses dari luar hanya lewat getter.
    private final String nama;
    private final String noHP;

    // CONSTRUCTOR: dipanggil otomatis saat objek subclass dibuat.
    public Penonton(String nama, String noHP) {
        this.nama = nama; // THIS: bedakan field milik objek dengan parameter.
        this.noHP = noHP;
    }

    public String getNama() {
        return nama;
    }

    public String getNoHP() {
        return noHP;
    }

    // ABSTRACT METHOD: tidak punya isi, wajib di-override oleh subclass.
    public abstract String getKategori();

    public abstract String getDetail();
}
