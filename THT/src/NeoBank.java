import java.util.Scanner;

public class NeoBank {

    static Nasabah[]  daftarNasabah  = new Nasabah[10]; // DB pusat bank — nasabah disimpan di sini, tapi rekening-rekeningnya berdiri sendiri di DB pusat, ga tergantung sama profil nasabahnya (agregasi)
    static Rekening[] semuaRekening  = new Rekening[30]; // DB pusat bank — rekening disimpan di sini
    static int        jmlNasabah     = 0; // jumlah awal di 0 in semua
    static int        jmlRekeningDB  = 0; 
    static int        counterRekNo   = 1000; // nomor rekening otomatis 
    static Rekening rekeningAktif = null; // variabel global untuk menyimpan rekening yang sedang login, dipakai di menu transaksi
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        CustomerService cs = new CustomerService("Andi"); // CS yang akan melayani laporan nasabah
        System.out.println("Halo, Selamat Datang di NeoBank System");

        int pilihan; // variabel untuk menyimpan pilihan menu dari user
        do {
            tampilkanMenu(); // tampilkan menu utama setiap kali selesai satu aksi dari nasabah
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt(); // baca input pilihan menu
            sc.nextLine(); // untuk membersihkan newline setelah nextInt()

            switch (pilihan) { // switch-case untuk menu utama
                case 1 -> registrasiNasabah();
                case 2 -> bukaRekening();
                case 3 -> simulasiLogin();
                case 4 -> transaksi();
                case 5 -> hubungiCS(cs);
                case 0 -> System.out.println("Terima kasih sudah pakai NeoBank.");
                default -> System.out.println("Pilihan tidak valid, coba lagi ya.");
            }

        } while (pilihan != 0);
        simulasiTutupAkun();
        sc.close();
    }

    static void tampilkanMenu() { // menu utama yang muncul setiap kali selesai satu aksi dari nasabah
        System.out.println("MENU UTAMA :");
        System.out.println(" 1. Registrasi Nasabah Baru");
        System.out.println(" 2. Buka Rekening");
        System.out.println(" 3. Simulasi Login");
        System.out.println(" 4. Transaksi");
        System.out.println(" 5. Hubungi Customer Service");
        System.out.println(" 0. Keluar");
    }

    static void registrasiNasabah() { // daftar nasabah baru ke sistem, tapi belum punya rekening 
        System.out.println("Registrasi Nasabah Baru");
        System.out.print("Nama lengkap: ");
        String nama = sc.nextLine();
        System.out.print("No. KTP     : ");
        String ktp = sc.nextLine();

        for (int i = 0; i < jmlNasabah; i++) { // ngecek apakah KTP sudah terdaftar atau belum
            if (daftarNasabah[i].getNoKTP().equals(ktp)) { // KTP udah kedaftar, ga boleh registrasi lagi
                System.out.println("KTP sudah terdaftar!");
                return;
            }
        }

        daftarNasabah[jmlNasabah++] = new Nasabah(nama, ktp);
        System.out.println("Registrasi berhasil! Selamat datang, " + nama + "!");
    }

    static void bukaRekening() {
        System.out.println("Buka Rekening Baru"); // buat nambahin rekening baru ke profil nasabah, tapi rekeningnya tetap berdiri sendiri di DB pusat
        Nasabah nasabah = cariNasabah();
        if (nasabah == null) return;

        System.out.println("Jenis rekening:"); //pilihan jenis rekening beserta syaratnya
        System.out.println("  1. Reguler (ada biaya admin Rp2.500/tarik)");
        System.out.println("  2. Prioritas (bebas admin, min tarik Rp700.000)");
        System.out.print("Pilih: ");
        int jenis = sc.nextInt(); sc.nextLine();

        System.out.print("Setoran awal (Rp): "); // setoran awal bisa langsung masuk ke rekening baru, tapi rekeningnya tetap berdiri sendiri di DB pusat
        double setorAwal = sc.nextDouble(); sc.nextLine();
        System.out.print("Buat PIN (6 digit): ");
        String pin = sc.nextLine();

        String noRek = "NEBA" + (++counterRekNo); // pas nasabah nambah rekening baru, nomor rekeningnya bakal otomatis jadi unik
        Rekening rek;

        if (jenis == 1) { // jenis rekening Reguler
            rek = new RekeningReguler(noRek, nasabah.getNama(), setorAwal, pin);
        } else if (jenis == 2) {
            rek = new RekeningPrioritas(noRek, nasabah.getNama(), setorAwal, pin);
        } else {
            System.out.println("Pilihan tidak valid.");
            return;
        }

        semuaRekening[jmlRekeningDB++] = rek; // buat nyimpen ke DB pusat
        nasabah.tambahRekening(rek);
        System.out.println("Rekening berhasil dibuat, No. Rekening: " + noRek);
    }

    static void simulasiLogin() {
        System.out.println("Simulasi Login");
        Nasabah nasabah = cariNasabah();
        if (nasabah == null) return; // pastikan nasabahnya ada dulu sebelum lanjut ke login rekening

        if (nasabah.getJumlahRekening() == 0) {
            System.out.println("Kamu belum memiliki rekening. Buat rekening dulu ya.");
            return;
        }

        for (int i = 0; i < nasabah.getJumlahRekening(); i++) { // nampilin daftar rekening milik nasabah
            Rekening r = nasabah.getDaftarRekening()[i];
            System.out.println("  [" + (i + 1) + "] " + r.getNomorRekening() + " - " + r.getNamaPemilik());
        }
        System.out.print("\nMasukkan No. Rekening: ");
        String noRek = sc.nextLine();

        Rekening rek = cariRekeningDiNasabah(nasabah, noRek); // pastikan rekeningnya ada di dalam profil nasabah sebelum lanjut ke verifikasi PIN
        if (rek == null) {
            System.out.println("Rekening tidak ditemukan di profil Anda.");
            return;
        }

        System.out.print("Masukkan PIN: ");
        String pin = sc.nextLine();

        if (!rek.verifikasiPIN(pin)) { // verifikasiPIN() dari interface Otorisasi
            System.out.println("PIN salah! Akses ditolak.");
            rekeningAktif = null; // pastikan ga ada sisa session login sebelumnya
            return;
        }

        rekeningAktif = rek; // simpan rekening yang berhasil login ke variabel global
        System.out.println("Login berhasil! Selamat datang, " + rek.getNamaPemilik());
        System.out.println("Sekarang kamu bisa pilih menu 4 untuk transaksi.");
    }

    static void transaksi() { // polimorfisme
        if (rekeningAktif == null) {
            System.out.println("Kamu belum login! Silakan pilih menu 3 dulu.");
            return;
        }

        System.out.println("Transaksi (Login sebagai: " + rekeningAktif.getNamaPemilik() + ")");
        System.out.println("  1. Setor"); 
        System.out.println("  2. Tarik");
        System.out.println("  3. Cek Saldo");
        System.out.println("  0. Logout");
        System.out.print("  Pilih: ");
        int opsi = sc.nextInt(); sc.nextLine();

        switch (opsi) {
            case 1 -> {
                System.out.print("  Jumlah setor (Rp): ");
                rekeningAktif.setor(sc.nextDouble()); sc.nextLine();
            }
            case 2 -> {
                System.out.print("  Jumlah tarik (Rp): ");
                rekeningAktif.tarik(sc.nextDouble()); sc.nextLine(); // polimorfisme: Reguler vs Prioritas beda aturan
            }
            case 3 -> System.out.printf("  Saldo saat ini: Rp%.2f%n", rekeningAktif.getSaldo());
            case 0 -> {
                System.out.println("  Logout berhasil. Sampai jumpa, " + rekeningAktif.getNamaPemilik() + "!");
                rekeningAktif = null; // bersihkan session login
            }
            default -> System.out.println("  Pilihan tidak valid.");
        }
    }

    static void hubungiCS(CustomerService cs) {
        System.out.println("Hubungi Customer Service");
        Nasabah nasabah = cariNasabah();
        if (nasabah == null) return;

        System.out.print("Tulis keluhan kamu: ");
        String keluhan = sc.nextLine();
        cs.pelaporanKeluhan(nasabah, keluhan); // asosiasi umum: nasabah & CS bertemu lewat metode ini
    }

    static void simulasiTutupAkun() { // simulasi untuk menutup akun nasabah, tapi rekening-rekening yang tadinya ada di profil nasabah itu masih bisa diakses dari DB pusat (agregasi), sedangkan buku mutasi yang ada di dalam rekening itu otomatis ikut musnah kalo rekeningnya dihapus (komposisi)
        System.out.println("Simulasi untuk Penutupan Akun Nasabah");
        Nasabah nasabah = cariNasabah();
        if (nasabah == null) return;

        System.out.println("Menutup profil nasabah: " + nasabah.getNama());
        System.out.println("Rekening yang terdaftar di profil ini:");

        for (int i = 0; i < nasabah.getJumlahRekening(); i++) { // nampilin rekening nasabah sebelum dihapus
            Rekening r = nasabah.getDaftarRekening()[i];
            System.out.println("  - " + r.getNomorRekening() + " | Saldo: Rp" + r.getSaldo());
        }

        for (int i = 0; i < jmlNasabah; i++) {  // Hapus profil nasabah dari sistem (set null = lepas referensi)
            if (daftarNasabah[i] == nasabah) {
                daftarNasabah[i] = null;
                jmlNasabah--;
                break;
            }
        }

        //Profil nasabah telah di-set null (dihapus dari memori)
        // untuk analisis agregasinya
        // Rekening-rekening yang tadinya di profil nasabah masih ada
        // di array semuaRekening[] yang letaknya di DB pusat
        // jadi kita bisa akses rekening-rekening itu meskipun profil nasabahnya udah kehapus

        // untuk analisis komposisinya
        // BukuMutasi dibuat di dalam constructor Rekening & disimpan private.
        // Tidak ada referensi ke BukuMutasi dari luar Rekening.
        // ika objek Rekening di-null & di-GC, BukuMutasi otomatis ikut musnah.");

        System.out.println("Rekening masih bisa diakses dari DB pusat:"); // ini bukti bahwa rekening-rekening itu berdiri sendiri di DB pusat, ga tergantung sama profil nasabahnya (agregasi)
        for (int i = 0; i < jmlRekeningDB; i++) { // nampilin semua rekening yang masih ada di DB pusat, termasuk yang tadi udah dihapus profil nasabahnya
            if (semuaRekening[i] != null) {
                System.out.println("  ✓ " + semuaRekening[i].getNomorRekening()
                    + " a.n. " + semuaRekening[i].getNamaPemilik()
                    + " | Saldo: Rp" + semuaRekening[i].getSaldo());
            }
        }
    }

    static Nasabah cariNasabah() { // untuk nyari nasabah berdasarkan KTP, dipakai di beberapa menu yang butuh input KTP
        System.out.print("Masukkan No. KTP: ");
        String ktp = sc.nextLine();
        for (int i = 0; i < jmlNasabah; i++) {
            if (daftarNasabah[i] != null && daftarNasabah[i].getNoKTP().equals(ktp)) {
                return daftarNasabah[i];
            }
        }
        System.out.println("Nasabah tidak ditemukan."); // kalo ga ada nasabah dengan KTP tersebut
        return null;
    }

    static Rekening cariRekeningDiNasabah(Nasabah nasabah, String noRek) { // untuk nyari rekening di dalam profil nasabah berdasarkan nomor rekening, dipakai di simulasi login
        for (int i = 0; i < nasabah.getJumlahRekening(); i++) {
            if (nasabah.getDaftarRekening()[i].getNomorRekening().equals(noRek)) {
                return nasabah.getDaftarRekening()[i];
            }
        }
        System.out.println("Rekening tidak ditemukan."); // kalo ga ada rekening dengan nomor tersebut
        return null;
    }
}