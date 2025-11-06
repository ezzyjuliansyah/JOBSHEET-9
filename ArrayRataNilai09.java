import java.util.Scanner;
public class ArrayRataNilai09 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int n = sc.nextInt();
        int[] nilaiMhs= new int[n];
        double totalLulus = 0;
        double totalTidakLulus = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;

        for (int i = 0; i < nilaiMhs.length; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-"+ (i+1) +" : ");
            nilaiMhs[i] = sc.nextInt();

            if (nilaiMhs[i] > 70) {
                totalLulus += nilaiMhs[i];
                jumlahLulus++;
            } else {
                totalTidakLulus += nilaiMhs[i];
                jumlahTidakLulus++;
            } 
        }
        if ( totalLulus > 0) {
            double rataLulus = totalLulus/jumlahLulus;
            System.out.println("Rata-rata nilai lulus: "+ rataLulus);
        }
        if (totalTidakLulus > 0) {
            double rataTidakLulus = totalTidakLulus/jumlahTidakLulus;
            System.out.println("Rata-rata nilai tidak lulus: "+ rataTidakLulus);
            
        }
    }
}