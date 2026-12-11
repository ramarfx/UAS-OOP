import java.util.List;

// ABSTRAKSI: kontrak penyimpanan tiket. Service tidak tahu detail penyimpanannya.
public interface TiketRepository {
    void simpan(Tiket tiket);
    List<Tiket> findAll();
    Tiket findByKode(String kodeTiket);
}
