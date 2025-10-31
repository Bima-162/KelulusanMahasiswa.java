import java.util.Scanner;

public class KelulusanMahasiswa {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // untuk menginput data
        System.out.print("Masukkan nama mahasiswa: ");
        String nama = scanner.nextLine();

        System.out.print("Masukkan nilai ujian akhir: ");
        int nilai = scanner.nextInt();

        // buat proses kelulusan
        String status;
        if (nilai >= 60) {
            status = "Lulus";
        } else {
            status = "Tidak Lulus";
        }

        System.out.println("\n=== Hasil Kelulusan ===");
        System.out.println("Nama   : " + nama);
        System.out.println("Status : " + status);
        System.out.println("anjing");

        scanner.close();
    }
}
