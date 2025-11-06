import java.util.Scanner;
public class ArraySearchNilai09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan banyaknya nilai yang akan diinput: ");
        int jumlah = sc.nextInt();
        int[] arrNilai = new int [jumlah];
        int key;
        int hasil = -1;

        for (int i = 0; i < jumlah; i++) {
            System.out.print("Masukkan nilai Ke- "+(i + 1)+": ");
            arrNilai [i] = sc.nextInt();
        }

        System.out.print("Masukkan nilai yng ingin dicari: ");
        key = sc.nextInt();

        for (int i = 0; i < arrNilai.length; i++) {
            if (key == arrNilai [i]) {
               hasil = i;
               break;
            }
        }
        System.out.println();
        if (hasil != -1) {
            System.out.println("Nilai " + key + "ditemukan pada hasil ke "+ (hasil+1 ));
        } else {
            System.out.println("Nilai " + key + "Tidak ditemukan dalam array.");
        }
    }
}