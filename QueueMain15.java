import java.util.Scanner;

public class QueueMain15 {
    public static void main(String[] args) {

        QueueLinkedList15 antrian = new QueueLinkedList15();
        Scanner sc = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=== ANTRIAN LAYANAN UNIT KEMAHASISWAAN ===");
            System.out.println("1. Daftar Antrian");
            System.out.println("2. Panggil Antrian");
            System.out.println("3. Tampil Antrian Terdepan");
            System.out.println("4. Tampil Antrian Paling Akhir");
            System.out.println("5. Tampil Semua Antrian");
            System.out.println("6. Jumlah Mahasiswa Mengantri");
            System.out.println("7. Cek Antrian Kosong");
            System.out.println("8. Cek Antrian Penuh");
            System.out.println("9. Kosongkan Antrian");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilihan = sc.nextInt();
            sc.nextLine();

            switch (pilihan) {

                case 1:
                    // daftar antrian - mahasiswa input datanya
                    System.out.print("Masukkan NIM: ");
                    String nim = sc.nextLine();
                    System.out.print("Masukkan Nama: ");
                    String nama = sc.nextLine();
                    System.out.print("Masukkan Keperluan: ");
                    String keperluan = sc.nextLine();
                    MahasiswaAntri15 mhs = new MahasiswaAntri15(nim, nama, keperluan);
                    antrian.enqueue(mhs);
                    break;

                case 2:
                    // panggil antrian terdepan
                    antrian.dequeue();
                    break;

                case 3:
                    // tampil antrian terdepan
                    antrian.tampilDepan();
                    break;

                case 4:
                    // tampil antrian paling akhir
                    antrian.tampilBelakang();
                    break;

                case 5:
                    // tampil semua antrian
                    antrian.tampilSemua();
                    break;

                case 6:
                    // tampil jumlah antrian
                    antrian.jumlahAntrian();
                    break;

                case 7:
                    // cek antrian kosong
                    if (antrian.isEmpty()) {
                        System.out.println("Antrian KOSONG.");
                    } else {
                        System.out.println("Antrian TIDAK kosong.");
                    }
                    break;

                case 8:
                    // cek antrian penuh
                    if (antrian.isFull()) {
                        System.out.println("Antrian PENUH.");
                    } else {
                        System.out.println("Antrian belum penuh, "
                                + (antrian.maxSize - antrian.size)
                                + " slot tersisa.");
                    }
                    break;

                case 9:
                    // kosongkan antrian
                    antrian.clear();
                    break;

                case 0:
                    System.out.println("Terima kasih!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid, coba lagi.");
            }

        } while (pilihan != 0);

        sc.close();
    }
}