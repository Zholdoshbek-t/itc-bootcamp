package classwork.maps;

import java.util.HashMap;
import java.util.Map;

public class MainEqualsHashCode {
    public static void main(String[] args) {
        UserKey userKey = new UserKey(10);
//        UserKey userKeyDuplicate = new UserKey(10);
//        System.out.println(userKey.equals(userKeyDuplicate));
        Map<UserKey, String> map = new HashMap<>();
        map.put(userKey, "Tilek"); // map.hash(10) -> index 3
//        map.put(userKeyDuplicate, "Ariet");
//        System.out.println(map.get(new UserKey(10)));
        System.out.println(map.get(userKey)); // map.hash(10) -> index 3 -> table[3] => Tilek
        userKey.id = 20;
        System.out.println(map.get(userKey)); // 20.hashCode -> 20 -> map.hash(20) -> index 5 -> tables[5] => null
    }
}
