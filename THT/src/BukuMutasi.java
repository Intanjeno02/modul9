public class BukuMutasi {
    private String nomorRekening; // untuk mengaitkan buku mutasi dengan rekening tertentu

    public BukuMutasi(String nomorRekening) { // komposisi: dibuat otomatis saat rekening dibuat
        this.nomorRekening = nomorRekening;
        System.out.println("Buku mutasi untuk rekening " + nomorRekening + " sudah siap untuk dipakai.");
    }

    public void catatLog(String aktivitas) { // untuk mencatat tiap log transaksi
        System.out.println("  [Catatan Mutasi untuk rekening " + nomorRekening + "] : " + aktivitas);
    }
}