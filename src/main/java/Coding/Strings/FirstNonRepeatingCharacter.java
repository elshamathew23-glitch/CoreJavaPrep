package Coding.Strings;

import java.util.*;
import java.util.stream.Collectors;

public class FirstNonRepeatingCharacter {
    public static void main(String[] args) {
        String word = "bookkeeper";

        // JAVA 8
        Map<Character, Long> res = word.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, () -> new LinkedHashMap<>(), Collectors.counting()));
        //res.forEach((ch,lon)->System.out.println("key::"+ch+"value::"+lon));

        for (Map.Entry<Character, Long> entry : res.entrySet()) {
            if (entry.getValue() == 1) {
               System.out.println("First Non Repeating character is :  " + entry.getKey());
                break;
            }
        }
        //ALTERNATE METHOD

        String wor = "Leeetco";
        Optional<Character> resul = wor.chars()
                .mapToObj(c->(char) c)
                .collect(Collectors.groupingBy(c->c,()->new LinkedHashMap<>(),Collectors.counting()))
                .entrySet().stream()
                .filter(entry ->entry.getValue()==1)
                .map(Map.Entry::getKey)
                .findFirst();
        resul.ifPresent(c->System.out.println(c));

   // Normal JAVA

        Map<Character, Integer> charGroup = new LinkedHashMap<>();
        for (Character ch : word.toCharArray()) {
            if (charGroup.containsKey(ch)) {
                charGroup.put(ch, charGroup.get(ch) + 1);
            } else {
                charGroup.put(ch, 1);
            }
        }
        System.out.println(" Character with maximum frequency : \n  ");
        for (Map.Entry<Character, Integer> entry : charGroup.entrySet()) {

            if (entry.getValue() == 1) {
                System.out.println("First Non Repeating character is :  " + entry.getKey());
                break;
            }}




        String words = "swiss";
        Map<Character,Long> result = words.chars()
                .mapToObj(c->(char) c)
                .collect(Collectors.groupingBy(c->c,() ->new LinkedHashMap<>(),Collectors.counting()));
                //.entrySet().stream()
                result.forEach((chars,count)-> System.out.println(chars +" : " +count));
        }


    }
