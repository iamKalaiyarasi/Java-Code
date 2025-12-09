package Java8;

import java.util.stream.IntStream;

public class FizzBuzz {

    public static void main(String args[]){
//        for(int i = 0; i <= 10; i++){
//
//            if(i % 3 == 0 && i % 5 == 0){
//                System.out.println("FizzBuzz");
//            } else if(i % 3 == 0){
//                System.out.println("Fizz");
//            } else if(i % 5 == 0){
//                System.out.println("Buzz");
//            } else {
//                System.out.println(i);
//            }
//
//        }

//        Java 8

        IntStream.rangeClosed(1, 100).mapToObj(i -> i % 3 == 0 && i % 5 == 0 ? "FizzBuzz"
                : i % 3 == 0 ? "Fizz"
                : i % 5 == 0 ? "Buzz"
                : String.valueOf(i)).forEach(System.out::println);



    }
}
