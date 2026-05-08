public class MahasiswaAntri15 {
    String nim;
    String nama;
    String keperluan;

    // konstruktor
    public MahasiswaAntri15(String nim, String nama, String keperluan) {
        this.nim       = nim;
        this.nama      = nama;
        this.keperluan = keperluan;
    }

    // tampil info mahasiswa
    void tampilInfo() {
        System.out.printf("NIM: %-15s Nama: %-15s Keperluan: %s%n",
                nim, nama, keperluan);
    }
}