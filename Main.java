class Penonton {
    private String nama;
    private String noHP;

    public Penonton(String nama, String noHP) {
        this.nama = nama;
        this.noHP = noHP;
    }

    public String getNama() {
        return nama;
    }

    public String getNoHP() {
        return noHP;
    }
}

class VIP extends Penonton {
    private String fasilitas;

    public VIP(String nama, String noHP, String fasilitas) {
        super(nama, noHP);
        this.fasilitas = fasilitas;
    }

    public String getFasilitas() {
        return fasilitas;
    }
}

class Reguler extends Penonton {
    private String zona;

    public Reguler(String nama, String noHP, String zona) {
        super(nama, noHP);
        this.zona = zona;
    }

    public String getZona() {
        return zona;
    }
}

class TiketMasuk {
    private String kodeTiket;
    private Penonton penonton;
    private double harga;
    private static int jumlahTiket = 0;

    public TiketMasuk(String kodeTiket, Penonton penonton, double harga) {
        this.kodeTiket = kodeTiket;
        this.penonton = penonton;
        setHarga(harga);
        jumlahTiket++;
    }

    public TiketMasuk(String kodeTiket, Penonton penonton) {
        this(kodeTiket, penonton, 150000);
    }

    public void setHarga(double harga) {
        if (harga < 0) {
            System.out.println("Harga tidak boleh negatif!");
            return;
        }
        this.harga = harga;
    }

    public static int getJumlahTiket() {
        return jumlahTiket;
    }

    public void tampilkanInfo() {
        System.out.println("Kode Tiket : " + kodeTiket);
        System.out.println("Nama       : " + penonton.getNama());
        System.out.println("No HP      : " + penonton.getNoHP());
        if (penonton instanceof VIP) {
            System.out.println("Fasilitas  : " + ((VIP) penonton).getFasilitas());
        } else if (penonton instanceof Reguler) {
            System.out.println("Zona       : " + ((Reguler) penonton).getZona());
        }
        System.out.println("Harga      : Rp" + harga);
    }
}

public class Main {
    public static void main(String[] args) {
        VIP vip = new VIP("Rama", "08123456789", "Meet & Greet");
        Reguler reg = new Reguler("Dina", "08987654321", "Festival A");

        TiketMasuk t1 = new TiketMasuk("T001", vip, 500000);
        TiketMasuk t2 = new TiketMasuk("T002", reg);

        t1.tampilkanInfo();
        System.out.println();
        t2.tampilkanInfo();
        System.out.println();
        System.out.println("Total tiket: " + TiketMasuk.getJumlahTiket());
    }
}
