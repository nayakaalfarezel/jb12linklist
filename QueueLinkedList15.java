public class QueueLinkedList15 {

    NodeAntri15 head;  // antrian terdepan
    NodeAntri15 tail;  // antrian paling akhir
    int size;          // jumlah antrian
    int maxSize = 10;  // batas maksimal antrian

    // cek antrian kosong
    boolean isEmpty() {
        return head == null;
    }

    // cek antrian penuh
    boolean isFull() {
        return size >= maxSize;
    }

    // kosongkan antrian
    void clear() {
        head    = null;
        tail    = null;
        size    = 0;
        System.out.println("Antrian berhasil dikosongkan.");
    }

    // tambah antrian (enqueue) - masuk dari belakang
    void enqueue(MahasiswaAntri15 mhs) {
        if (isFull()) {
            System.out.println("Antrian penuh! Tidak bisa menambah antrian.");
        } else {
            NodeAntri15 node = new NodeAntri15(mhs);
            if (isEmpty()) {
                head = node;
                tail = node;
            } else {
                tail.next = node;
                tail      = node;
            }
            size++;
            System.out.println("Mahasiswa " + mhs.nama
                    + " berhasil masuk antrian ke-" + size + ".");
        }
    }

    // panggil antrian (dequeue) - keluar dari depan
    void dequeue() {
        if (isEmpty()) {
            System.out.println("Antrian kosong! Tidak ada yang bisa dipanggil.");
        } else {
            System.out.println("Memanggil antrian terdepan:");
            head.data.tampilInfo();
            head = head.next;
            if (head == null) {
                tail = null;
            }
            size--;
        }
    }

    // tampil antrian terdepan
    void tampilDepan() {
        if (isEmpty()) {
            System.out.println("Antrian kosong!");
        } else {
            System.out.println("Antrian terdepan:");
            head.data.tampilInfo();
        }
    }

    // tampil antrian paling akhir
    void tampilBelakang() {
        if (isEmpty()) {
            System.out.println("Antrian kosong!");
        } else {
            System.out.println("Antrian paling akhir:");
            tail.data.tampilInfo();
        }
    }

    // tampil jumlah mahasiswa yang mengantri
    void jumlahAntrian() {
        System.out.println("Jumlah mahasiswa yang masih mengantri: "
                + size + " orang.");
    }

    // tampil semua antrian
    void tampilSemua() {
        if (isEmpty()) {
            System.out.println("Antrian kosong!");
        } else {
            System.out.println("====== Daftar Antrian ======");
            NodeAntri15 tmp = head;
            int no = 1;
            while (tmp != null) {
                System.out.print("Antrian ke-" + no + " | ");
                tmp.data.tampilInfo();
                tmp = tmp.next;
                no++;
            }
            System.out.println("============================");
        }
    }
}