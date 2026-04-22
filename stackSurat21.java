public class stackSurat21 {

    surat21[] stack;
    int top;
    int size;

    // Constructor
    public stackSurat21(int size) {
        this.size = size;
        stack = new surat21[size];
        top = -1;
    }

    // Mengecek apakah stack penuh
    public boolean isFull() {
        if (top == size - 1) {
            return true;
        } else {
            return false;
        }
    }

    // Mengecek apakah stack kosong
    public boolean isEmpty() {
        if (top == -1) {
            return true;
        } else {
            return false;
        }
    }

    // Memasukkan surat ke stack (Terima Surat)
    public void push(surat21 surat) {
        if (!isFull()) {
            top++;
            stack[top] = surat;
            System.out.println("Surat dari " + surat.getNamaMahasiswa() + " berhasil diterima.");
        } else {
            System.out.println("Stack penuh! Surat tidak dapat diterima.");
        }
    }

    // Mengambil surat teratas dari stack (Proses Surat)
    public surat21 pop() {
        if (!isEmpty()) {
            surat21 s = stack[top];
            top--;
            return s;
        } else {
            System.out.println("Stack kosong! Tidak ada surat untuk diproses.");
            return null;
        }
    }

    // Melihat surat teratas tanpa menghapus (Lihat Surat Terakhir)
    public surat21 peek() {
        if (!isEmpty()) {
            return stack[top];
        } else {
            System.out.println("Stack kosong! Tidak ada surat yang masuk.");
            return null;
        }
    }

    // Mencari surat berdasarkan nama mahasiswa
    public boolean cariSurat(String nama) {
        boolean ditemukan = false;
        System.out.println("\nHasil pencarian surat atas nama \"" + nama + "\":");
        System.out.println("─────────────────────────────────────────");

        for (int i = top; i >= 0; i--) {
            if (stack[i].getNamaMahasiswa().equalsIgnoreCase(nama)) {
                stack[i].tampilInfo();
                System.out.println("─────────────────────────────────────────");
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            System.out.println("Surat atas nama \"" + nama + "\" tidak ditemukan.");
        }

        return ditemukan;
    }

    // Menampilkan semua surat di stack
    public void print() {
        if (isEmpty()) {
            System.out.println("Stack kosong! Tidak ada surat.");
        } else {
            System.out.println("─────────────────────────────────────────────────────");
            System.out.printf("%-5s %-20s %-15s %-20s %-10s%n",
                    "No", "Nama Mahasiswa", "NIM", "Jenis Izin", "Durasi");
            System.out.println("─────────────────────────────────────────────────────");
            for (int i = top; i >= 0; i--) {
                System.out.printf("%-5d %-20s %-15s %-20s %-10d hari%n",
                        (top - i + 1),
                        stack[i].getNamaMahasiswa(),
                        stack[i].getIdSurat(),
                        stack[i].getKeteranganIzin(),
                        stack[i].getDurasi());
            }
            System.out.println("─────────────────────────────────────────────────────");
        }
    }
}