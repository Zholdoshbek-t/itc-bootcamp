package classwork.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
//        List<String> filledLetters = List.of("a", "b", "c");
//        filledLetters.add("Str");
//        List<String> letters = new ArrayList<>(List.of("a", "b", "c"));
        List<String> names = new ArrayList<>(); // [a,b,c]
        names.add("Sanzhar");
        names.add("Nargiza");
        names.add("Ariet");
        names.add("ABC");
        names.add("CDE");

//        for(String n : names) {
//            if (n.equals("Ariet")) {
//                names.remove(n);
//            }
//        }

        names.removeIf(name -> name.equals("Ariett"));
        System.out.println(names);

        // O(1) names.get(2);  names.values[2]

        // CDE -> for loop (names) O(n)

//        LinkedList<String> names2 = new LinkedList<>();
//        names2.add("Name1"); // Node(Name1).next()
//        names2.add("Name2"); // Node(Name2).next()
//        names2.add("Name3"); // Node(Name3)
//
//        for (int i = 0; i < names.size(); i++) {
//            if (names.get(i).equals("Ariet")) {
//                names.remove(names.get(i));
//            }
//        }
//        System.out.println(names);
//
//        for (String name : names) {
//            System.out.println(name);
//        }
//
//        names.forEach(n -> {
//            System.out.println(n);
//        });
//        System.out.println(names.isEmpty());
//        names.clear();
//        System.out.println(names.isEmpty());
//        System.out.println(names.size());
//        String[] names = new String[2];
//        names[0] = "Tilke";
//        names[1] = "Neymar";
//        String[] namesBigger = new String[4];
//        namesBigger[0] = names[0];
//        namesBigger[1] = names[1];
//        namesBigger[2] = "aasd";
//        names = namesBigger;
//        System.out.println(Arrays.toString(names));
    }
}
