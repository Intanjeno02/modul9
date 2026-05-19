import java.util.ArrayList;

public class RSSehat {
    private String nama;
    private final Ruang[] daftarRuang;
    private ArrayList<Dokter> daftarDokter = new ArrayList<>();

    public RSSehat(String nama) {
        this.nama = nama;
        this.daftarRuang = new Ruang[2];
        this.daftarRuang[0] = new Ruang("R001", 10);
        this.daftarRuang[1] = new Ruang("R002", 15);
        this.daftarDokter = new ArrayList<>();
    }

    public String getnama(){
        return nama;
    }

    public void addDokter(Dokter dokter) {
        this.daftarDokter.add(dokter);
    }

    public void tampilkanDokter() {
        for (Dokter dokter : daftarDokter) {
            System.out.println("Nama Dokter : " + dokter.getNama() + " (Spesialis saat ini : " + dokter.getSpesialis() + ")");
        }
    }

    public void tampilkanRuang() {
        for (Ruang ruang : daftarRuang) {
            System.out.println("No. Registrasi : " + ruang.getNomerReg() + " (Kapasitas Maksimal Ruangan : " + ruang.getKapasitas() + ")");
        }
    }
}
