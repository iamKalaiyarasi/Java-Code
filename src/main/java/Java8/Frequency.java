package Java8;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Frequency {

    public static void main(String args[]) {
        List<String> list = Arrays.asList("apple", "banana", "apple", "banana", "apple");

//        String[] list = {"apple", "banana", "apple", "banana", "apple"};
//        for (int i = 0; i < list.length; i++) {
//        if (list[i].equals(list[k])) {


        for (int i = 0; i < list.size(); i++) {
            int count = 1;
            boolean alreadyCount = false;
            for (int k = 0; k < i; k++) {
                if (list.get(i).equals(list.get(k))) {
                    alreadyCount = true;
                    break;
                }
            }

            if (alreadyCount) {
                continue;
            }

            for (int j = i + 1; j < list.size(); j++) {
                if (list.get(i).equals(list.get(j))) {
                    count++;
                }
            }
            System.out.println(list.get(i) + "=" + count);
        }

//        Java 8


        Map<String, Long> result = list.stream().collect(Collectors.groupingBy(s -> s, Collectors.counting()));

        System.out.println(result);

        result.forEach((k, v) -> System.out.println(k + "=" + v));

    }

}
