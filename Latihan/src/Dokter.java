public class Dokter {
    private String nama;
    private String spesialis;
    private Pasien pasien;

    public Dokter(String nama, String spesialis) {
        this.nama = nama;
        this.spesialis = spesialis;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama){
        this.nama = nama;
    }

    public String getSpesialis() {
        return spesialis;
    }

    public void setSpesialis(String spesialis) {
        this.spesialis = spesialis;
    }

    public void periksa(Pasien pasien) {
        System.out.println("Nama Dokter : " + nama);
        System.out.println("Spesialis saat ini: " + spesialis);
        System.out.println("Nama Pasien : " + pasien.getNama());
        System.out.println("Umur Pasien : " + pasien.getUmur());

    }
}
