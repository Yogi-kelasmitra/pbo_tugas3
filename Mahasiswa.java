public class Mahasiswa {
    private String nama;
    private String nim;

    // Getter Nama
    public String getNama() {
        return nama;
    }

    // Setter Nama
    public void setNama(String nama) {
        this.nama = nama;
    }

    // Getter NIM
    public String getNim() {
        return nim;
    }

    // Setter NIM dengan validasi 10 digit
    public void setNim(String nim) {
        if (nim != null && nim.matches("\\d{10}")) {
            this.nim = nim;
        } else {
            throw new IllegalArgumentException("NIM harus terdiri dari tepat 10 digit angka!");
        }
    }

    // Constructor (opsional)
    public Mahasiswa(String nama, String nim) {
        setNama(nama);
        setNim(nim); 
    }
}
