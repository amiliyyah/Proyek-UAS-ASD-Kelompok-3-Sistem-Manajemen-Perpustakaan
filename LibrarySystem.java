import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

// 1. STRUKTUR DATA: Membuat Class Buku sebagai representasi data
class Buku {
    String judul;
    String idBuku;

    public Buku(String idBuku, String judul) {
        this.idBuku = idBuku;
        this.judul = judul;
    }

    @Override
    public String toString() {
        return "[" + idBuku + "] " + judul;
    }
}

public class LibrarySystem {

    // 2. SORTING & 4. REKURSI: Implementasi Quick Sort berdasarkan ID Buku
    // Ini memenuhi syarat REKURSI karena memanggil dirinya sendiri (quickSort)
    public static void quickSort(ArrayList<Buku> list, int low, int high) {
        if (low < high) {
            int pi = partition(list, low, high);

            // Panggilan Rekursif (Recursion)
            quickSort(list, low, pi - 1);
            quickSort(list, pi + 1, high);
        }
    }

    private static int partition(ArrayList<Buku> list, int low, int high) {
        String pivot = list.get(high).idBuku;
        int i = (low - 1);

        for (int j = low; j < high; j++) {
            // Bandingkan String ID Buku
            if (list.get(j).idBuku.compareTo(pivot) < 0) {
                i++;
                Collections.swap(list, i, j);
            }
        }
        Collections.swap(list, i + 1, high);
        return i + 1;
    }

    // 3. SEARCHING: Implementasi Binary Search
    // Efisien untuk mencari data yang sudah disortir
    public static int binarySearch(ArrayList<Buku> list, String searchId) {
        int left = 0;
        int right = list.size() - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            String midId = list.get(mid).idBuku;

            int res = searchId.compareTo(midId);

            // Jika ditemukan
            if (res == 0)
                return mid;

            // Jika searchId lebih besar, abaikan bagian kiri
            if (res > 0)
                left = mid + 1;
            // Jika searchId lebih kecil, abaikan bagian kanan
            else
                right = mid - 1;
        }
        return -1; // Tidak ditemukan
    }

    public static void main(String[] args) {
        ArrayList<Buku> daftarBuku = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        // Data awal (Dummy Data)
        daftarBuku.add(new Buku("B003", "Struktur Data Java"));
        daftarBuku.add(new Buku("B001", "Algoritma Dasar"));
        daftarBuku.add(new Buku("B005", "Pemrograman Web"));
        daftarBuku.add(new Buku("B002", "Basis Data"));
        daftarBuku.add(new Buku("B004", "Jaringan Komputer"));

        System.out.println("=== SISTEM PERPUSTAKAAN (JAVA) ===");

        while (running) {
            System.out.println("\nMenu:");
            System.out.println("1. Tampilkan Buku (Belum Urut)");
            System.out.println("2. Urutkan Buku (Quick Sort - Recursive)");
            System.out.println("3. Cari Buku (Binary Search)");
            System.out.println("4. Keluar");
            System.out.print("Pilih: ");
            
            int pilihan = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (pilihan) {
                case 1:
                    System.out.println("\n--- Daftar Buku ---");
                    for (Buku b : daftarBuku) {
                        System.out.println(b);
                    }
                    break;
                case 2:
                    System.out.println("\nSedang mengurutkan data dengan Quick Sort...");
                    quickSort(daftarBuku, 0, daftarBuku.size() - 1);
                    System.out.println("Data berhasil diurutkan berdasarkan ID!");
                    break;
                case 3:
                    // Validasi: Binary Search butuh data terurut
                    // Kita asumsikan user sudah memilih no 2, atau kita urutkan otomatis dulu
                    quickSort(daftarBuku, 0, daftarBuku.size() - 1); 
                    
                    System.out.print("\nMasukkan ID Buku yang dicari (Misal B003): ");
                    String target = scanner.nextLine();
                    
                    long startTime = System.nanoTime(); // Cek performa
                    int resultIndex = binarySearch(daftarBuku, target);
                    long endTime = System.nanoTime();

                    if (resultIndex != -1) {
                        System.out.println("DITEMUKAN: " + daftarBuku.get(resultIndex));
                        System.out.println("Waktu pencarian: " + (endTime - startTime) + " nanoseconds");
                    } else {
                        System.out.println("Buku dengan ID " + target + " tidak ditemukan.");
                    }
                    break;
                case 4:
                    running = false;
                    System.out.println("Terima kasih.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
        scanner.close();
    }
}