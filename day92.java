import java.util.Scanner;

public class day92 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka desimal: ");
        double angka = input.nextDouble();

        System.out.println("Hasil ceil  : " + Math.ceil(angka));
        System.out.println("Hasil floor : " + Math.floor(angka));
        System.out.println("Hasil round : " + Math.round(angka));

        input.close();
    }
}
