public class Mesin {
    private String noSeri;
    private int Kapasitas;

    public Mesin(String noSeri, int kapasitas) {
        this.noSeri = noSeri;
        this.Kapasitas = Kapasitas;
    }

    public void tampilkanDetail() {
        System.out.println("Mesin (" + noSeri+ ", " + Kapasitas + " CC)");
    }
}
