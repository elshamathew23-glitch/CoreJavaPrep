package Coding.Strings;


import java.util.LinkedHashMap;
import java.util.stream.Collectors;

public class FormatString {
    //From aabbccc -- > a2b2c3
//    public static void main(String[] args) {
//        String input = "aaaabbbcccc";
//        if (input == null || input.isBlank()) {
//            System.out.println("Invalid");
//        }
//        StringBuilder result = new StringBuilder();
//        int count =1;
//        for(int i =1; i< input.length();i++) {
//            if (input.charAt(i) != input.charAt(i - 1)) {
//                count++;
//            } else{
//                result = result.append(input.charAt(i-1)).append(count);
//                count = 1;
//            }
//
//        }
//            result.append(input.charAt(input.length()-1)).append(count).toString();
//            System.out.println(result);
//        }
//      //OUTPUT : a2b3c4

    public static void main(String[] args) {
        String input = "aabbbcccc";
        StringBuilder result = new StringBuilder();
        int count = 1;

        for (int i = 0; i < input.length(); i++) {
            // Check if the next character matches the current one
            if (i + 1 < input.length() && input.charAt(i) == input.charAt(i + 1)) {
                count++;
            } else {
                // Append the character and its total count, then reset count
                result.append(input.charAt(i)).append(count);
                count = 1;
            }
        }

        System.out.println(result.toString()); // Output: a2b3c4

        String word = "aabbccc";

        // JAVA 8
        String result1 = word.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, () -> new LinkedHashMap<>(), Collectors.counting()))
                .entrySet().stream()
                .map(e-> ""+ e.getKey()+e.getValue())
                .collect(Collectors.joining());
        System.out.println("-------------"+result1);
    }


}
