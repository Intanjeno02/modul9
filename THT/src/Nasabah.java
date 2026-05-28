public class Nasabah {
    private String nama;
    private String noKTP;
    private Rekening[] daftarRekening = new Rekening[3]; // // Agregasi: max 3 rekening per nasabah, tapi rekening bisa berdiri sendiri
    private int jumlahRekening = 0; //jumlah awal di 0 in semua

    public Nasabah(String nama, String noKTP) {
        this.nama  = nama;
        this.noKTP = noKTP;
    }

    public String getNama() {
        return nama; 
    }

    public String getNoKTP() {
        return noKTP; 
    }

    public boolean tambahRekening(Rekening rekening) { // buat nambahin rekening ke daftar rekening nasabah
        if (jumlahRekening >= 3) {
            System.out.println("  Maksimal 3 rekening per nasabah!");
            return false;
        }
        daftarRekening[jumlahRekening++] = rekening;
        System.out.println("  Rekening " + rekening.getNomorRekening() + " berhasil ditambahkan ke profil.");
        return true;
    }

    public Rekening[] getDaftarRekening() {
        return daftarRekening; 
    }
    public int getJumlahRekening() {
        return jumlahRekening; 
    }   
}