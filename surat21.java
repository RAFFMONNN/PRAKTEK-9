public class surat21 {
    String idSurat;
    String namaMahasiswa;
    String kelas;
    String jenisIzin;
    int durasi;

    surat21() {

    }

    surat21(String idSurat, String namaMahasiswa, String kelas, String jenisIzin, int durasi) {
        this.idSurat = idSurat;
        this.namaMahasiswa = namaMahasiswa;
        this.kelas = kelas;
        this.jenisIzin = jenisIzin;
        this.durasi = durasi;
    }

    public String getIdSurat() {
        return idSurat;
    }

    public String getNamaMahasiswa() {
        return namaMahasiswa;
    }

    public String getJenisIzin() {
        return jenisIzin;
    }

    public int getDurasi() {
        return durasi;
    }

    public String getKeteranganIzin() {
        if (jenisIzin.equalsIgnoreCase("S")) {
            return "Sakit";
        } else if (jenisIzin.equalsIgnoreCase("I")) {
            return "Izin Keperluan Lain";
        } else {
            return "Tidak Diketahui";
        }
    }

    // Menampilkan informasi surat
    public void tampilInfo() {
        System.out.println("ID SURAT            : " + idSurat);
        System.out.println("Nama Mahasiswa : " + namaMahasiswa);
        System.out.println("Jenis Izin     : " + getKeteranganIzin());
        System.out.println("Durasi         : " + durasi + " hari");
    }
}
