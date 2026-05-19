public class Main {
    public static void Main(String[] args) {
        Ban[] setBanBaru = new Ban[4];
        setBanBaru[0] = new Ban("star", 20);
        setBanBaru[1] = new Ban("star", 20);
        setBanBaru[2] = new Ban("star", 20);
        setBanBaru[3] = new Ban("star", 20);

        Mobil mobill= new Mobil("Buccari ", "Ungu", "V7", 2000);

        mobill.pasangSetBan(setBanBaru);

        mobill..tampilkanSpesifikasi();

        Montir montirSenior = new Montir("MTR-010", "Erinn");
        montirSenior.lakukanQualityControl(mobilPrototipe);

        mobilPrototipe = null;

    }
}