package Java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Count {

    public static void main(String args[]){

        List<String> input = Arrays.asList("apple", "orange", "banana","graps", "pineapple","greenapple");

//        long count = input.stream().filter(c -> c.startsWith("g")).count();

//        List<String> sameValue = input.stream().filter(c -> c.startsWith("e")).collect(Collectors.toList());
//
//
//        List<String> sameValue2 = input.stream().filter(c -> c.endsWith("e")).collect(Collectors.toList());
//
//        System.out.println(sameValue);

        char target = 'a';
        int count = 0;

        for(int i = 0; i < input.size(); i++){
            String current = input.get(i);
            if(current.length() > 0 && current.charAt(0) == target){
                count++;
            }
        }
        System.out.println(count);
    }
}
