import java.util.Scanner;

public class day100 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int a = input.nextInt();

        for (int i = -a; i <= a; i++) {
            if (i > 0){
                System.out.println(i+ " Positif ");
            } else if (i < 0 ){
                System.out.println(i+ " Negatif");
            }else {
                System.out.println(i+ " Nol");
            }
        }
    }
}
