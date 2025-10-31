package tugas1;

import java.util.Scanner;

public class NotaRestoranSederhana {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Maksimal 10 menu supaya lebih sederhana
        String[] namaMenu = new String[10];
        double[] hargaMenu = new double[10];
        int[] jumlahMenu = new int[10];
        int banyakMenu = 0;

        System.out.println("=== Aplikasi Nota Restoran Sederhana ===");
        System.out.println("Ketik 'selesai' jika sudah selesai memesan.\n");

        while (true) {
            System.out.print("Nama menu: ");
            String nama = input.nextLine();

            if (nama.equalsIgnoreCase("selesai")) {
                break; // keluar dari perulangan jika input 'selesai'
            }

            System.out.print("Harga menu: ");
            double harga = input.nextDouble();

            System.out.print("Jumlah: ");
            int jumlah = input.nextInt();
            input.nextLine(); // membersihkan sisa enter

            // Cek apakah menu sudah pernah dipesan
            boolean ada = false;
            for (int i = 0; i < banyakMenu; i++) {
                if (namaMenu[i].equalsIgnoreCase(nama)) {
                    jumlahMenu[i] += jumlah; // tambahkan jumlahnya
                    ada = true;
                    break;
                }
            }
            // Jika belum ada, tambahkan menu baru ke array
            if (!ada) {
                namaMenu[banyakMenu] = nama;
                hargaMenu[banyakMenu] = harga;
                jumlahMenu[banyakMenu] = jumlah;
                banyakMenu++;
            }
        }

        // Tampilkan nota
        double total = 0;
        System.out.println("\n========== NOTA PEMESANAN ==========");
        for (int i = 0; i < banyakMenu; i++) {
            double subtotal = hargaMenu[i] * jumlahMenu[i];
            System.out.printf("%-15s x%d = Rp %.2f\n", namaMenu[i], jumlahMenu[i], subtotal);
            total += subtotal;
        }

        System.out.println("------------------------------------");
        System.out.printf("TOTAL HARGA: Rp %.2f\n", total);
        System.out.println("====================================");
        System.out.println("Terima kasih telah memesan!");

        input.close();
    }
}