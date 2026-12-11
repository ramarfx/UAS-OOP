import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Implementasi penyimpanan tiket menggunakan ArrayList di memori.
public class InMemoryTiketRepository implements TiketRepository {
    private final List<Tiket> daftarTiket = new ArrayList<>();

    @Override
    public void simpan(Tiket tiket) {
        daftarTiket.add(tiket);
    }

    @Override
    public List<Tiket> findAll() {
        return Collections.unmodifiableList(daftarTiket);
    }

    @Override
    public Tiket findByKode(String kodeTiket) {
        for (Tiket tiket : daftarTiket) {
            if (tiket.getKodeTiket().equalsIgnoreCase(kodeTiket)) {
                return tiket;
            }
        }
        return null;
    }
}
