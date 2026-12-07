
/**
 * Metode rekursif adalah metode pemrograman yang memanggil 
 * fungsi itu sendiri hingga mencapai kondisi berhenti.
 */

import java.util.Scanner;

public class day97 {
    
    
    static int faktorial(int angka ){
        if (angka ==1 ){
            return 1;
        }else {
            return angka * faktorial(angka - 1);
        }
    }
    
    
    public static void main(String[] args) {
        Scanner dl = new Scanner(System.in);

        System.out.print("Masukan Angka : ");
        int angka = dl.nextInt();

        System.out.println("hasil faktorial : " + faktorial(angka));

    }
}
