import java.util.List;

// SRP: menangani aturan/operasi bisnis tiket, bukan input atau tampilan menu.
// DIP: bergantung pada interface TiketRepository, bukan implementasi ArrayList.
public class TiketService {
    private final TiketRepository repository;

    public TiketService(TiketRepository repository) {
        this.repository = repository;
    }

    public void tambahTiket(Tiket tiket) {
        repository.simpan(tiket);
    }

    public List<Tiket> getSemuaTiket() {
        return repository.findAll();
    }

    public Tiket cariTiket(String kodeTiket) {
        return repository.findByKode(kodeTiket);
    }

    public void bayarTiket(String kodeTiket) {
        Tiket tiket = wajibTemukan(kodeTiket);
        tiket.bayar();
    }

    public void batalkanTiket(String kodeTiket) {
        Tiket tiket = wajibTemukan(kodeTiket);
        tiket.batalkan();
    }

    public double hitungTotalPendapatan() {
        double total = 0;
        for (Tiket tiket : repository.findAll()) {
            if (tiket.getStatus() == StatusTiket.LUNAS) {
                // OCP: harga dihitung secara polimorfis oleh subclass Tiket.
                total += tiket.hitungHarga();
            }
        }
        return total;
    }

    private Tiket wajibTemukan(String kodeTiket) {
        Tiket tiket = repository.findByKode(kodeTiket);
        if (tiket == null) {
            throw new IllegalArgumentException("Tiket tidak ditemukan.");
        }
        return tiket;
    }
}
