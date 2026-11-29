import java.util.Scanner;

public class day89 {

    // Method non-void
    static int tambah(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka pertama: ");
        int angka1 = input.nextInt();

        System.out.print("Masukkan angka kedua: ");
        int angka2 = input.nextInt();

        int hasil = tambah(angka1, angka2);

        System.out.println("Hasil: " + hasil);

        input.close();
    }
}








