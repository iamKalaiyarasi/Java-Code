package Java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class toUpperCase {

    public static void main(String[] args){

        List<String> upper = Arrays.asList("java", "c++", "c", "python");

        List<String> result =  upper.stream().map(String::toUpperCase).collect(Collectors.toList());

                System.out.println(result);


    }
}
