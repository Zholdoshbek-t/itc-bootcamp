package classwork.generics;

public class Pair<K, V> {

    private K key;
    private V value;

    Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    void print() {
        System.out.println(key + " : " + value);
    }
}
