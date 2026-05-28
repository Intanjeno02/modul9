public class Main {
    public static void main(String[] args) {
        Ban[] setBanBaru = new Ban[4];
        setBanBaru[0] = new Ban("Bridgestone", 20);
        setBanBaru[1] = new Ban("Bridgestone", 20);
        setBanBaru[2] = new Ban("Bridgestone", 20);
        setBanBaru[3] = new Ban("Bridgestone", 20);

        Mobil mobilPrototipe = new Mobil("Bugatti", "Ungu", "V7", 2000);

        mobilPrototipe.pasangSetBan(setBanBaru);

        mobilPrototipe.tampilkanSpesifikasi();

        Montir montirSenior = new Montir("MTR-010", "Erinn");

        montirSenior.lakukanQualityControl(mobilPrototipe);

        mobilPrototipe = null;

        System.out.println("Mobil dihancurkan.");
        System.out.println("Ban masih ada: "+ setBanBaru[0].getSpesifikasi());
    }
}