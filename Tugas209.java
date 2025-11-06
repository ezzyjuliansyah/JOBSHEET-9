import java.util.Scanner;

public class Tugas209 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah pesanan: ");
        int jumlahPesanan = input.nextInt();
        input.nextLine(); 

        String[] namaPesanan = new String[jumlahPesanan];
        double[] hargaPesanan = new double[jumlahPesanan];

        for (int i = 0; i < jumlahPesanan; i++) {
            System.out.println("Pesanan ke-" + (i + 1));
            System.out.print("Nama makanan/minuman: ");
            namaPesanan[i] = input.nextLine();
            System.out.print("Harga: ");
            hargaPesanan[i] = input.nextDouble();
            input.nextLine(); 
        }

        double totalBiaya = 0;
        System.out.println(" Daftar Pesanan:");
        for (int i = 0; i < jumlahPesanan; i++) {
            System.out.printf("- %s: Rp%.2f\n", namaPesanan[i], hargaPesanan[i]);
            totalBiaya += hargaPesanan[i];
        }

        System.out.printf("\n Total Biaya: Rp%.2f\n", totalBiaya);
    }
}