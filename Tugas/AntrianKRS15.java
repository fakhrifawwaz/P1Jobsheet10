package Tugas;

public class AntrianKRS15 {

    Mahasiswa15[] data;
    int front, rear, size, max;
    int totalDilayani;
    final int MAX_DILAYANI = 30;

    public AntrianKRS15(int max) {
        this.max = max;
        this.data = new Mahasiswa15[max];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
        this.totalDilayani = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == max;
    }

    // untuk mengecek apakah dpa bisa melayani apa tidak
    public boolean isDPAPenuh() {
        return totalDilayani >= MAX_DILAYANI;
    }

    public void tambahAntrian(Mahasiswa15 mhs) {
        if (isFull()) {
            System.out.println("Antrian penuh! Tidak dapat menambah mahasiswa.");
            return;
        }
        rear = (rear + 1) % max;
        data[rear] = mhs;
        size++;
        System.out.println(mhs.getNama() + " berhasil masuk ke antrian. " +
                           "[Antrian ke-" + size + "]");
    }

    // untuk memanggil 2 mhs secara langsung
    public void panggilAntrian() {
        if (isEmpty()) {
            System.out.println("Antrian kosong, tidak ada mahasiswa yang dipanggil.");
            return;
        }
        if (isDPAPenuh()) {
            System.out.println("DPA sudah mencapai batas maksimal " + MAX_DILAYANI + " mahasiswa!");
            return;
        }

        System.out.println("Memanggil antrian untuk proses KRS:");
        int jumlahDipanggil = Math.min(2, size); 

        for (int i = 0; i < jumlahDipanggil; i++) {
            if (isDPAPenuh()) {
                System.out.println("Batas DPA tercapai saat pemanggilan.");
                break;
            }
            Mahasiswa15 mhs = data[front];
            front = (front + 1) % max;
            size--;
            totalDilayani++;
            System.out.print("  [" + totalDilayani + "] Dilayani: ");
            mhs.tampilkanData();
        }
    }

    public void tampilkanSemua() {
        if (isEmpty()) {
            System.out.println("Antrian kosong.");
            return;
        }
        System.out.println("Daftar Semua Antrian KRS:");
        System.out.println("No. NIM - NAMA - PRODI - KELAS");
        for (int i = 0; i < size; i++) {
            int index = (front + i) % max;
            System.out.print("  " + (i + 1) + ". ");
            data[index].tampilkanData();
        }
    }

    public void tampilkan2Terdepan() {
        if (isEmpty()) {
            System.out.println("Antrian kosong.");
            return;
        }
        System.out.println("2 Antrian Terdepan:");
        System.out.println("No. NIM - NAMA - PRODI - KELAS");
        int tampil = Math.min(2, size);
        for (int i = 0; i < tampil; i++) {
            int index = (front + i) % max;
            System.out.print("  " + (i + 1) + ". ");
            data[index].tampilkanData();
        }
    }

    public void lihatAkhir() {
        if (isEmpty()) {
            System.out.println("Antrian kosong.");
            return;
        }
        System.out.print("Antrian paling akhir: ");
        data[rear].tampilkanData();
    }

    public void kosongkanAntrian() {
        if (isEmpty()) {
            System.out.println("Antrian sudah kosong.");
            return;
        }
        front = 0;
        rear = -1;
        size = 0;
        System.out.println("Antrian berhasil dikosongkan.");
    }

    public int getJumlahAntrian() {
        return size;
    }

    public int getTotalDilayani() {
        return totalDilayani;
    }

    public int getBelumKRS() {
        return size;
    }

    public int getSisaKapasitasDPA() {
        return MAX_DILAYANI - totalDilayani;
    }
}