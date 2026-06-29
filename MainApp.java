import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        // 1. Inisialisasi HeroDAO
        HeroDAO dao = new HeroDAO();

        System.out.println("=== MEMULAI OPERASI UPDATE & DELETE ===");

        // 2. Eksekusi UPDATE: Edit ID 1 agar levelnya naik jadi 100
        System.out.println("\n> Mengupdate level Hero ID 1...");
        dao.updateLevel(1, 100);

        // 3. Eksekusi DELETE: Hapus Hero dengan ID 2
        System.out.println("\n> Menghapus Hero ID 2...");
        dao.hapusHero(2);

        // 4. Eksekusi READ: Ambil semua data terbaru untuk pembuktian
        System.out.println("\n=== DATA HERO TERBARU DI DATABASE ===");

        // Mengambil List data Hero dari kelas HeroDAO
        List<Hero> daftarHero = dao.ambilSemuaHero();

        if (daftarHero.isEmpty()) {
            System.out.println("Database kosong atau tidak ada data hero.");
        } else {
            for (Hero hero : daftarHero) {
                System.out.println("ID: " + hero.getId() +
                                   " | Nama: " + hero.getNama() +
                                   " | Level: " + hero.getLevel());
            }
        }
        System.out.println("======================================");
    }
}