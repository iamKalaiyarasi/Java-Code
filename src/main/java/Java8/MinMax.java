package Java8;

import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;

public class MinMax {

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

//        int min = list.stream().mapToInt(Integer::intValue).min().orElseThrow();
//        int max = list.stream().mapToInt(Integer::intValue).max().orElseThrow();
//        System.out.println(min);
//
//        System.out.println(max);

        int min = list.get(0);
        int max = list.get(0);

        for (int i = 1; i < list.size(); i++) {
            int current = list.get(i);
            if (current < min) {
                min = current;
            }
            if (current > max) {
                max = current;
            }

        }
        System.out.println(min);
        System.out.println(max);


//    ================================= To find small and large using string ===========================================================

        List<String> words = Arrays.asList("banana", "apple", "grape", "cherry", "mango");


        String smallest = words.get(0);
        String largest = words.get(0);

        for (int i = 1; i < words.size(); i++) {

            String current = words.get(i);
            if (current.compareTo(smallest) < 0) {
                smallest = current;
            }
            if (current.compareTo(largest) > 0) {

                largest = current;
            }
        }
        System.out.println(smallest);
        System.out.println(largest);


    }

}
