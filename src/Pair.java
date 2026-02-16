import java.util.HashMap;

public class Pair <K,V> {

    private K key;
    private V value;
    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null!");
        }
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "(Key: " + key + ", Value: " + value + ")";
    }
    public static <K,V>Pair<K,V>Create(K key,V value){
        return new Pair<>(key,value);

    }
}
