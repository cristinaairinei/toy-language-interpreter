package model.adt;
import java.util.Map;

//holds variables and values
public interface MyIDictionary<K, V> {
    V get(K key); // throws exception if key is not defined
    void put(K key, V value);
    boolean isDefined(K key);
    Map<K, V> getContent();
    MyIDictionary<K, V> deepCopy();

}
