public class Hero {
    private int id;
    private String nama;
    private int level;

    // Constructor untuk membuat objek Hero
    public Hero(int id, String nama, int level) {
        this.id = id;
        this.nama = nama;
        this.level = level;
    }

    // Getter dan Setter (Harus ada agar bisa dipanggil di MainApp)
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }
}