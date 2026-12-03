package classwork.maps;

import classwork.sets.User;

import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {
        Map<String, Boolean> personIsStudentMap = new HashMap<>(
            Map.of( // table = [null, null, (ariet -> tilek -> maks), null, sanzhar, null]
                "Ariet", true, // ariet.hashCode() -> 321323 -> map.hash(321323) -> 2 => table[2] = ("Ariet", true)
                "Sanzhar", true, // sanzhar.hashCode() -> 35432 -> map.hash(35432) -> 4 => table[4] = ("Sanzhar", true)
                "Tilek", false, // tilek.hashCode() -> 321323 -> map.hash(321323) -> 2 => table[2] != ("Tilek", false)
                    // ariet.next.next => maks
                    // ariet.next => tilek
                    // tilek.next => maks
                    // maks.next => null
                "Maks", true // maks.hashCode() -> 321323 -> map.hash(321323) -> 2 => table[2] != ("Maks", true)

            // personIsStudentMap.get("Maks")
            // "Maks".hashCode() -> 321323
            // map.hash(321323)  -> 2
            // (Ariet,true -> Tilek,false -> Maks,false)
            // "Maks".equals("Ariet") -> false
            // Ariet.next == null ?
            // "Maks".equals("Tilek") -> false
            // Tilek.next == null ?
            // "Maks".equals("Maks") -> true
            // return "Maks" value -> false
            )
        );
        Set<String> keys = personIsStudentMap.keySet();
//        System.out.println(keys);
        Collection<Boolean> values = personIsStudentMap.values();
//        System.out.println(values);
        Set<Map.Entry<String, Boolean>> entries = personIsStudentMap.entrySet();

//        for (String key : personIsStudentMap.keySet()) {
//            System.out.println(key);
//        }
//        for (Boolean val : personIsStudentMap.values()) {
//            System.out.println(val);
//        }
        for (Map.Entry<String, Boolean> entry : personIsStudentMap.entrySet()) {
//            System.out.println(entry.getKey() + " : " + entry.getValue());
            if (entry.getKey().equals("Sanzhar")) {
                entry.setValue(false);
            }
        }
//        System.out.println(personIsStudentMap);

        personIsStudentMap.forEach((name, isStudent) -> {
            System.out.println(name + " is student ? " + isStudent);
        });

        System.exit(0);

        Map<String, String> namePhones = new HashMap<>();
//        String tileksNumber = namePhones.put("Tilek", "0700707070"); // map.get Tilek -> null
        namePhones.put("Tilek", "0700707070"); // map.get Tilek -> null
        namePhones.put("Sanzhar", "0555555555");
        namePhones.put("Ariet", "0700700700");
        namePhones.putIfAbsent("Tilek", "0700202020");
//        namePhones.replace("Ariet", "0333399399");
//        System.out.println(tileksNumber);
//        tileksNumber = namePhones.put("Tilek", "0777777777"); // map.get Tilek -> 0700707070
//        System.out.println(tileksNumber);
//        tileksNumber = namePhones.put("Tilek", "0222222222"); // map.get Tilek -> 0777777777
//        System.out.println(tileksNumber);

        String sanzharsNumber = namePhones.get("Sanzhar");
//        System.out.println("Sanzhar's phone number is " + sanzharsNumber);
//        System.out.println("Ariet's phone number is " + namePhones.get("Ariet"));
//        String nonExistingValue = namePhones.get("Samat");
        String nonExistingValue = namePhones.getOrDefault("Samat", "Unknown");
//        System.out.println("Samat's phone number is " + nonExistingValue);

//        System.out.println(namePhones.containsKey("Tilek"));
//        System.out.println(namePhones.containsValue("0777502030"));
//        System.out.println(namePhones.containsValue("0555555555"));

        System.out.println(namePhones);
        System.out.println("Размер мапы " + namePhones.size());
        System.out.println("Мапа пустая ? " + namePhones.isEmpty());
        namePhones.clear();
        System.out.println("Размер мапы " + namePhones.size());
        System.out.println("Мапа пустая ? " + namePhones.isEmpty());

//        String tileksNumber = namePhones.remove("tilek");
//        boolean tilekIsRemoved = namePhones.remove("Tilek", "0700707071");
//        System.out.println(namePhones);
//        System.out.println(tileksNumber);
//        System.out.println("Tilek is removed : " + tilekIsRemoved);


        User ariet = new User(1, "Ariet");
        User sanzhar = new User(2, "Sanzhar");
        Map<Long, User> users = new HashMap<>(); //
        users.put(3728642784L, ariet);
        users.put(3728642785L, sanzhar);

        Map<String, String> treeMap = new TreeMap<>();
        Map<String, String> linkedHashMap = new LinkedHashMap<>();

        // [1,2,3,4,5] arr[2] = 1 arr[0] = 1
    }
}
