public class Ruangan {
    private String nomerReg;
    private int kapasitas;

    public Ruangan(String nomerReg, int kapasitas) {
        this.nomerReg = nomerReg;
        this.kapasitas = kapasitas;
    }

    public String getNomerReg() {
        return nomerReg;
    }

    public int getKapasitas() {
        return kapasitas;
    }
}
