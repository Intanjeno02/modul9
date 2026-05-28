public class Main {
    public static void main(String[] args) {

        Dokter Dokterr = new Dokter("Dr. Intan", "Spesialis Penyakit Dalam");
        Dokter Dokters = new Dokter("Dr. Tata", "Orthopedi");

        Pasien Pasienn = new Pasien("Eila", 20);
        Pasien Pasiens = new Pasien("Sammy", 25);

        Dokterr.periksa(Pasienn);
        

        RSSehat rs = new RSSehat("RS Sehat");

        rs.addDokter(Dokterr);
        rs.addDokter(Dokters);

        rs.tampilkanDokter();
        rs.tampilkanRuang();

        rs = null;
    }
}
