 // Latihan : Deretan Bilangan Prima dari 1-N

import java.util.Scanner;

public class day99 {

    static boolean prima(int angka, int pembagi) {
        if (angka <= 1) {
            return false;
        }

        if (pembagi == angka) {
            return true;
        }

        if (angka % pembagi == 0) {
            return false;
        }

        return prima(angka, pembagi + 1);
    }

    static void tampilPrima(int N, int angka) {
        if (angka > N) {
            return;
        }

        if (prima(angka, 2)) {
            System.out.print(angka + " ");
        }

        tampilPrima(N, angka + 1);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nilai N: ");
        int N = input.nextInt();

        System.out.println("Bilangan prima dari 1 sampai " + N + ":");
        tampilPrima(N, 1);

        input.close();
    }
}
