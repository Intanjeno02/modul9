public class Main {
    public static void Main(String[] args) throws Exception {
        Daftar Dokterr = new Dokter("Dr. Intan", "Spesialis Penyakit Dalam");
        Daftar Dokters = new Dokter("Dr. Tata", "Orthopedi");

        Daftar Pasienn = new Pasien("Eila", 20);
        Daftar Pasiens = new Pasien("Sammy", 25);

        Dokterr.periksa(Pasienn);

        RSSehat rs = new RSSehat("RS Sehat");

        rs.addDokter(Dokterr);
        rs.addDokter(Dokters);

        rs.tampilkanDokter();
        rs.tampilkanRuang();
        
        rs = null;
    }
}
