
import java.util.Scanner;

public class day98 {


    static  int fibonacci(int N ){
        if (N == 1){
            return 0;

        } else if (N == 2 ){
            return 1;
        }else {
            return fibonacci( N - 1 ) + fibonacci( N - 2);
        }

    }
    public static void main(String[] args) {
        Scanner dl = new Scanner(System.in);

        System.out.print("Masukan jumlah deret : ");
        int N = dl.nextInt();
        for (int i = 1; i <= N; i++) {
            System.out.print(fibonacci(i) + " ");
            
        }
        dl.close();


    }
}
