import java.util.Scanner;

public class day96 {


    static int luasPersegi (int sisi){
        int luas = sisi * sisi;
        return luas;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukan Nilai Sisi : ");
        int sisi = input.nextInt();

        System.out.println("Luas Persegi : " +  luasPersegi (sisi));

        
    }
}
