public abstract class Rekening implements Otorisasi {
    private String nomorRekening; // Enkapsulasi: semua fieldnya private, ga bisa diakses sembarangan dari luar
    private String namaPemilik;
    private double saldo;
    private String pin;
    private BukuMutasi bukuMutasi; // Komposisi: tiap rekening itu punya buku mutasi sendiri dan akan dibuat otomatis saat rekening itu dibuat

    public Rekening(String nomorRekening, String namaPemilik, double saldoAwal, String pin) {
        this.nomorRekening = nomorRekening; //inisialisasi semua fieldnya di constructor
        this.namaPemilik   = namaPemilik;
        this.saldo         = saldoAwal;
        this.pin           = pin;
        this.bukuMutasi    = new BukuMutasi(nomorRekening); 
    }

    public String getNomorRekening() {
        return nomorRekening; 
    }

    public String getNamaPemilik() { 
        return namaPemilik; 
    }

    public double getSaldo() { 
        return saldo; 
    }

    @Override
    public boolean verifikasiPIN(String pin) {  // Implementasi dari interface Otorisasi
        return this.pin.equals(pin);
    }

    public void setor(double jumlah) { //buat nambahin saldo bank
        if (jumlah <= 0) {
            System.out.println("  Jumlah setoran harus lebih dari 0!");
            return;
        }
        saldo = saldo + jumlah;
    }

    public abstract void tarik(double jumlah);
    protected BukuMutasi getBukuMutasi() { //hanya bisa dipakai di subclass, tapi tidak bisa dipakai oleh kelas lain di luar
        return bukuMutasi; 
    }

    protected void setSaldo(double saldo) { 
        this.saldo = saldo; 
    }
}