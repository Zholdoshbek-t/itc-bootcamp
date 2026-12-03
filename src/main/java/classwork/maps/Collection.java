package classwork.maps;

import java.util.HashMap;
import java.util.Map;

public class Collection {
    public static void main(String[] args) {
        Map<String, Integer> scores = new HashMap<>();
        scores.put("Ariet", 90);
        scores.put("Tologon", 85);
        scores.put("Tima", 92);
        scores.put("Akti", 77);
        scores.put("Bayel", 55);
        scores.put("Era", 78);

        int max = 0;
        double aver = 0;
        int sum = 0;

        System.out.println(scores);
        Integer newPut = scores.put("Ariet", 66);
        scores.replace("Era", 65);
        System.out.println(scores);



        for (int score : scores.values()) {
            sum += score;
        }

         aver = (double) sum / scores.size();

        System.out.println(aver);

        for(int maxim : scores.values()) {
            if(maxim > max) {
                max = maxim;
            }
        }
        System.out.println(max);

    }
}


