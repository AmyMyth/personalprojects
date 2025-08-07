import java.util.HashMap;
import java.util.Map;

public class SimpleCache<K, V> {
    private class CacheEntry {
        V value;
        long expiryTime;
        CacheEntry(V value, long expiryTime) {
            this.value = value;
            this.expiryTime = expiryTime;
        }
    }

    private final Map<K, CacheEntry> cache = new HashMap<>();

    /**
     * Puts a value in the cache with a given TTL (in milliseconds).
     */
    public void put(K key, V value, long ttlMillis) {
        long expiryTime = System.currentTimeMillis() + ttlMillis;
        cache.put(key, new CacheEntry(value, expiryTime));
    }

    /**
     * Gets a value from the cache. Returns null if not present or expired.
     */
    public V get(K key) {
        CacheEntry entry = cache.get(key);
        if (entry == null) return null;
        if (System.currentTimeMillis() > entry.expiryTime) {
            cache.remove(key);
            return null;
        }
        return entry.value;
    }

    /**
     * Removes a value from the cache.
     */
    public void remove(K key) {
        cache.remove(key);
    }

    /**
     * Returns the number of valid (non-expired) entries in the cache.
     */
    public int size() {
        // Clean up expired entries
        cache.entrySet().removeIf(e -> System.currentTimeMillis() > e.getValue().expiryTime);
        return cache.size();
    }
}