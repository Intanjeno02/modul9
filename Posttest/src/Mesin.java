public class Mesin {
    private String noSeri;
    private int kapasitas;

    public Mesin(String noSeri, int kapasitas) {
        this.noSeri = noSeri;
        this.kapasitas = kapasitas;
    }

    public void tampilkanDetail() {
        System.out.println("Mesin (" + noSeri + ", " + kapasitas + " CC)");
    }
}