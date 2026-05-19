public class Ban {
    private String merk;
    private int ukuran;

    public Ban(String merk, int ukuran) {
        this.merk = merk;
        this.ukuran = ukuran;
    } 

    public String getSpesifikasi() {
        return "Merk: " + merk + ", Ring: " + ukuran;
    }
}
