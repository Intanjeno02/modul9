public class RekeningPrioritas extends Rekening {
    private static final double minimalTarik = 700000; // bebas admin tapi ada batas minimum wajib

    public RekeningPrioritas(String nomorRekening, String namaPemilik, double saldoAwal, String pin) {
        super(nomorRekening, namaPemilik, saldoAwal, pin);
    }

    @Override
    public void tarik(double jumlah) {
        if (jumlah < minimalTarik) {
            System.out.println("  Penarikan minimum Rp" + minimalTarik + " untuk jenis rekening Prioritas");
            return;
        }
    }
}