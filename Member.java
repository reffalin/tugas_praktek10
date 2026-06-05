import java.io.Serializable;

// Kelas Member harus Serializable agar bisa disimpan ke file
public class Member implements Serializable {

    private String id;
    private String nama;

    // Constructor untuk mengisi id dan nama
    public Member(String id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    // Getter ID
    public String getId() {
        return id;
    }

    // Getter Nama
    public String getNama() {
        return nama;
    }
}