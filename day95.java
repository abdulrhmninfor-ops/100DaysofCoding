import java.util.Scanner;

public class Main {

    static int tambah(int a, int b) {
        return a + b;
    }

    static int kurang(int a, int b) {
        return a - b;
    }

    static int kali(int a, int b) {
        return a * b;
    }

    static double bagi(int a, int b) {
        return (double) a / b;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka pertama: ");
        int a = input.nextInt();

        System.out.print("Masukkan angka kedua: ");
        int b = input.nextInt();

        System.out.println("Penjumlahan = " + tambah(a, b));
        System.out.println("Pengurangan = " + kurang(a, b));
        System.out.println("Perkalian = " + kali(a, b));

        if (b != 0) {
            System.out.println("Pembagian = " + bagi(a, b));
        } else {
            System.out.println("Tidak bisa dibagi nol");
        }

        input.close();
    }
}
