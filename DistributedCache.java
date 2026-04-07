import java.util.*;

class CacheNode {
    String key;
    String value;

    CacheNode(String key, String value) {
        this.key = key;
        this.value = value;
    }
}

abstract class Cache {
    protected Map<String, CacheNode> cacheMap;
    protected int capacity;
    protected int hits;
    protected int misses;

    Cache(int capacity) {
        this.capacity = capacity;
        this.cacheMap = new HashMap<>();
        this.hits = 0;
        this.misses = 0;
    }

    abstract void put(String key, String value);
    abstract String get(String key);
    abstract void displayStatistics();
}

// LRU Cache
class LRUCache extends Cache {
    private LinkedHashMap<String, CacheNode> lruMap;

    LRUCache(int capacity) {
        super(capacity);
        lruMap = new LinkedHashMap<>(capacity, 0.75f, true) {
            protected boolean removeEldestEntry(Map.Entry<String, CacheNode> eldest) {
                return size() > capacity;
            }
        };
    }

    @Override
    void put(String key, String value) {
        if (cacheMap.containsKey(key)) {
            lruMap.remove(key);
        } else if (lruMap.size() == capacity) {
            CacheNode removed = lruMap.entrySet().iterator().next().getValue();
            cacheMap.remove(removed.key);
        }
        CacheNode node = new CacheNode(key, value);
        lruMap.put(key, node);
        cacheMap.put(key, node);
    }

    @Override
    String get(String key) {
        if (cacheMap.containsKey(key)) {
            hits++;
            return cacheMap.get(key).value;
        } else {
            misses++;
            return null;
        }
    }

    @Override
    void displayStatistics() {
        System.out.println("Cache Hits: " + hits + ", Cache Misses: " + misses);
    }
}

// FIFO Cache
class FIFOCache extends Cache {
    private Queue<CacheNode> fifoQueue;

    FIFOCache(int capacity) {
        super(capacity);
        fifoQueue = new LinkedList<>();
    }

    @Override
    void put(String key, String value) {
        if (cacheMap.containsKey(key)) {
            cacheMap.get(key).value = value;
        } else {
            if (cacheMap.size() == capacity) {
                CacheNode removed = fifoQueue.poll();
                cacheMap.remove(removed.key);
            }
            CacheNode node = new CacheNode(key, value);
            fifoQueue.add(node);
            cacheMap.put(key, node);
        }
    }

    @Override
    String get(String key) {
        if (cacheMap.containsKey(key)) {
            hits++;
            return cacheMap.get(key).value;
        } else {
            misses++;
            return null;
        }
    }

    @Override
    void displayStatistics() {
        System.out.println("Cache Hits: " + hits + ", Cache Misses: " + misses);
    }
}

// MAIN CLASS
public class DistributedCache{
    private static Cache cache;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Select Cache Type: 1. LRU 2. FIFO");
        int choice = scanner.nextInt();
        System.out.println("Enter Cache Capacity:");
        int capacity = scanner.nextInt();

        cache = (choice == 1) ? new LRUCache(capacity) : new FIFOCache(capacity);

        while (true) {
            System.out.println("\n1. Put  2. Get  3. Statistics  4. Exit");
            int option = scanner.nextInt();

            switch (option) {
                case 1:
                    System.out.println("Enter key and value:");
                    String key = scanner.next();
                    String value = scanner.next();
                    cache.put(key, value);
                    System.out.println("Stored successfully!");
                    break;
                case 2:
                    System.out.println("Enter key:");
                    String k = scanner.next();
                    String val = cache.get(k);
                    System.out.println(val != null ? "Value: " + val : "Key not found!");
                    break;
                case 3:
                    cache.displayStatistics();
                    break;
                case 4:
                    System.exit(0);
            }
        }
    }
}
