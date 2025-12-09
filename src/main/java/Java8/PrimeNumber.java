package Java8;

import java.util.Scanner;

public class PrimeNumber {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if(funtion(n)){
            System.out.println("Prime: " + n);
        } else{
            System.out.println("Not Prime: " + n);
        }

        sc.close();
    }

        private static boolean funtion(int n){

            for(int i = 2; i * i <= n; i++){

                if(n % i == 0){
                    return false;
                }
            }
            return true;
        }


}
