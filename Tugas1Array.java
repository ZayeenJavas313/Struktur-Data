import java.util.Scanner;

public class Tugas1Array {

    // Kapasitas maksimum array
    static final int KAPASITAS = 10;

    // Array untuk menyimpan NIM dan Nama
    static String[] nim = new String[KAPASITAS];
    static String[] nama = new String[KAPASITAS];

    // Jumlah data yang tersimpan
    static int jumlahData = 0;

    // Scanner untuk input
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int pilihan;

        // Judul & Identitas
        System.out.println("======================================");
        System.out.println("        TUGAS STRUKTUR DATA ARRAY");
        System.out.println("======================================");
        System.out.println("Nama  : Ahmad Na'im");
        System.out.println("NIM   : 24106050031");
        System.out.println("Kelas : Struktur Data B");
        System.out.println("Prodi : Informatika");
        System.out.println("======================================");

        do {
            menu();
            pilihan = input.nextInt();
            input.nextLine(); // membersihkan buffer

            switch (pilihan) {
                case 1:
                    insertBeginning();
                    break;
                case 2:
                    insertAtPosition();
                    break;
                case 3:
                    insertEnd();
                    break;
                case 4:
                    deleteBeginning();
                    break;
                case 5:
                    deleteAtPosition();
                    break;
                case 6:
                    deleteEnd();
                    break;
                case 7:
                    deleteFirstOccurrence();
                    break;
                case 8:
                    showData();
                    break;
                case 9:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 9);
    }

    // ================= MENU =================
    static void menu() {
        System.out.println("\n=== MENU DATA MAHASISWA ===");
        System.out.println("1. Insert at Beginning");
        System.out.println("2. Insert at Given Position");
        System.out.println("3. Insert at End");
        System.out.println("4. Delete from Beginning");
        System.out.println("5. Delete at Given Position");
        System.out.println("6. Delete from End");
        System.out.println("7. Delete First Occurrence");
        System.out.println("8. Show Data");
        System.out.println("9. Exit");
        System.out.print("Pilih menu: ");
    }

    // Validasi NIM (hanya angka)
    static boolean validNIM(String n) {
        if (n.length() == 0) return false;

        for (int i = 0; i < n.length(); i++) {
            if (!Character.isDigit(n.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    // Validasi Nama (huruf dan spasi)
    static boolean validNama(String nm) {
        if (nm.length() == 0) return false;

        for (int i = 0; i < nm.length(); i++) {
            char c = nm.charAt(i);
            if (!Character.isLetter(c) && c != ' ') {
                return false;
            }
        }
        return true;
    }


    static void insertBeginning() {
        if (jumlahData == KAPASITAS) {
            System.out.println("Array penuh!");
            return;
        }

        System.out.print("Masukkan NIM  : ");
        String n = input.nextLine();
        if (!validNIM(n)) {
            System.out.println("NIM harus berupa angka!");
            return;
        }

        System.out.print("Masukkan Nama : ");
        String nm = input.nextLine();
        if (!validNama(nm)) {
            System.out.println("Nama harus berupa huruf!");
            return;
        }

        for (int i = jumlahData; i > 0; i--) {
            nim[i] = nim[i - 1];
            nama[i] = nama[i - 1];
        }

        nim[0] = n;
        nama[0] = nm;
        jumlahData++;

        System.out.println("Data berhasil ditambahkan.");
    }

    static void insertAtPosition() {
        if (jumlahData == KAPASITAS) {
            System.out.println("Array penuh!");
            return;
        }

        System.out.print("Masukkan posisi: ");
        int pos = input.nextInt();
        input.nextLine();

        if (pos < 0 || pos > jumlahData) {
            System.out.println("Posisi tidak valid!");
            return;
        }

        System.out.print("Masukkan NIM  : ");
        String n = input.nextLine();
        if (!validNIM(n)) {
            System.out.println("NIM harus berupa angka!");
            return;
        }

        System.out.print("Masukkan Nama : ");
        String nm = input.nextLine();
        if (!validNama(nm)) {
            System.out.println("Nama harus berupa huruf!");
            return;
        }

        for (int i = jumlahData; i > pos; i--) {
            nim[i] = nim[i - 1];
            nama[i] = nama[i - 1];
        }

        nim[pos] = n;
        nama[pos] = nm;
        jumlahData++;

        System.out.println("Data berhasil ditambahkan.");
    }

    static void insertEnd() {
        if (jumlahData == KAPASITAS) {
            System.out.println("Array penuh!");
            return;
        }

        System.out.print("Masukkan NIM  : ");
        String n = input.nextLine();
        if (!validNIM(n)) {
            System.out.println("NIM harus berupa angka!");
            return;
        }

        System.out.print("Masukkan Nama : ");
        String nm = input.nextLine();
        if (!validNama(nm)) {
            System.out.println("Nama harus berupa huruf!");
            return;
        }

        nim[jumlahData] = n;
        nama[jumlahData] = nm;
        jumlahData++;

        System.out.println("Data berhasil ditambahkan.");
    }

    static void deleteBeginning() {
        if (jumlahData == 0) {
            System.out.println("Data kosong!");
            return;
        }

        for (int i = 0; i < jumlahData - 1; i++) {
            nim[i] = nim[i + 1];
            nama[i] = nama[i + 1];
        }

        jumlahData--;
        System.out.println("Data berhasil dihapus.");
    }

    static void deleteAtPosition() {
        if (jumlahData == 0) {
            System.out.println("Data kosong!");
            return;
        }

        System.out.print("Masukkan posisi: ");
        int pos = input.nextInt();
        input.nextLine();

        if (pos < 0 || pos >= jumlahData) {
            System.out.println("Posisi tidak valid!");
            return;
        }

        for (int i = pos; i < jumlahData - 1; i++) {
            nim[i] = nim[i + 1];
            nama[i] = nama[i + 1];
        }

        jumlahData--;
        System.out.println("Data berhasil dihapus.");
    }

    static void deleteEnd() {
        if (jumlahData == 0) {
            System.out.println("Data kosong!");
            return;
        }

        jumlahData--;
        System.out.println("Data berhasil dihapus.");
    }

    static void deleteFirstOccurrence() {
        if (jumlahData == 0) {
            System.out.println("Data kosong!");
            return;
        }

        System.out.print("Masukkan NIM yang ingin dihapus: ");
        String target = input.nextLine();

        for (int i = 0; i < jumlahData; i++) {
            if (nim[i].equals(target)) {
                for (int j = i; j < jumlahData - 1; j++) {
                    nim[j] = nim[j + 1];
                    nama[j] = nama[j + 1];
                }
                jumlahData--;
                System.out.println("Data berhasil dihapus.");
                return;
            }
        }

        System.out.println("NIM tidak ditemukan.");
    }

    static void showData() {
        if (jumlahData == 0) {
            System.out.println("Data kosong!");
            return;
        }

        System.out.println("\nIndex | NIM           | Nama");
        System.out.println("---------------------------------");
        for (int i = 0; i < jumlahData; i++) {
            System.out.println(i + "     | " + nim[i] + " | " + nama[i]);
        }
    }
}
