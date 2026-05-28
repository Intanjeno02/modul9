public class RekeningReguler extends Rekening {
    private static final double biayaAdmin = 2500; // biaya ga akan berubah
 
    public RekeningReguler(String nomorRekening, String namaPemilik, double saldoAwal, String pin) {
        super(nomorRekening, namaPemilik, saldoAwal, pin); // panggil constructor Rekening 
    }
 
    @Override // polimorfisme 
    public void tarik(double jumlah) {
        double totalPotongan = jumlah + biayaAdmin;
        if (totalPotongan > getSaldo()) {
            System.out.println("Saldo kamu tidak cukup (harap masukkan jumlah yang lebih kecil atau setor dana terlebih dahulu)");
            return;
        }
        setSaldo(getSaldo() - totalPotongan);
        getBukuMutasi().catatLog("Tarik sebesar Rp" + jumlah + " + dan biaya admin Rp" + biayaAdmin);
        System.out.println("  Penarikan berhasil. Biaya admin Rp" + biayaAdmin + " dipotong.");
    }
}