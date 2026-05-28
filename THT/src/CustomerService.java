public class CustomerService { // kelas ini untuk menangani laporan nasabah, tapi CS ga punya hubungan langsung dengan rekening atau buku mutasi — ini asosiasi, bukan komposisi
    private String nama;

    public CustomerService(String nama) {
        this.nama = nama;
    }

    public void pelaporanKeluhan(Nasabah nasabah, String keluhan) {
        System.out.println("[CS atas nama : " + nama + "] Menerima laporan dari: " + nasabah.getNama());
        System.out.println("Keluhannya adalah : " + keluhan);
    }
}