public class KomputerServer {
    private Harddisk harddisk;
    private Monitor monitor;

    public KomputerServer(Harddisk harddisk) {
        this.harddisk = harddisk;
    }

    public void pasangMonitor(Monitor monitor) {
        this.monitor = monitor;
    }
 }


// komposisi itu saling bergantung, kalau salah satu objeknya dihapus maka objek lainnya juga akan terhapus. 
// kalo aggregasi itu tidak saling bergantung, jika salah satu objeknya dihapus maka objek lainnya tetap ada.
// kalo assosiasi itu hubungan antara dua kelas yang tidak memiliki kepemilikan, jadi objek dari kelas A bisa menggunakan objek dari kelas B tanpa harus memiliki atau mengelola siklus hidupnya.