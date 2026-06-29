import java.util.ArrayList;
import java.util.List;

public class HeroDAO {
    // Menggunakan ArrayList sebagai simulasi database di memori
    private final List<Hero> daftarHero;

    public HeroDAO() {
        daftarHero = new ArrayList<>();
        // Mengisi data awal
        daftarHero.add(new Hero(1, "Saitama", 50));
        daftarHero.add(new Hero(2, "Goku", 90));
        daftarHero.add(new Hero(3, "Naruto", 85));
    }

    // Method UPDATE: Mengubah level hero berdasarkan ID
    public void updateLevel(int id, int levelBaru) {
        for (Hero hero : daftarHero) {
            if (hero.getId() == id) {
                hero.setLevel(levelBaru);
                System.out.println("-> Berhasil: Level " + hero.getNama() + " diperbarui menjadi " + levelBaru);
                return;
            }
        }
        System.out.println("-> Gagal: Hero dengan ID " + id + " tidak ditemukan.");
    }

    // Method DELETE: Menghapus hero berdasarkan ID
    public void hapusHero(int id) {
        Hero heroYangDihapus = null;
        for (Hero hero : daftarHero) {
            if (hero.getId() == id) {
                heroYangDihapus = hero;
                break;
            }
        }

        if (heroYangDihapus != null) {
            daftarHero.remove(heroYangDihapus);
            System.out.println("-> Berhasil: " + heroYangDihapus.getNama() + " telah dihapus.");
        } else {
            System.out.println("-> Gagal: Hero dengan ID " + id + " tidak ditemukan.");
        }
    }

    // Method READ: Mengambil semua data hero (Fungsi ini yang dicari oleh MainApp)
    public List<Hero> ambilSemuaHero() {
        return daftarHero;
    }
}