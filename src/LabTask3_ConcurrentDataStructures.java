/**
 * Lab Task 3: Concurrent Data Structures
 * Objective: To implement and use thread-safe data structures.
 * 
 * This program demonstrates concurrent access to shared data structures
 * using CopyOnWriteArrayList and ConcurrentHashMap.
 */

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Random;

class ListWriter extends Thread {
    private CopyOnWriteArrayList<String> sharedList;
    private String threadName;
    
    public ListWriter(CopyOnWriteArrayList<String> list, String name) {
        this.sharedList = list;
        this.threadName = name;
    }
    
    @Override
    public void run() {
        Random random = new Random();
        for (int i = 0; i < 5; i++) {
            String data = threadName + "-Data-" + i;
            sharedList.add(data);
            System.out.println(threadName + " added: " + data);
            
            try {
                Thread.sleep(random.nextInt(100));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class ListReader extends Thread {
    private CopyOnWriteArrayList<String> sharedList;
    private String threadName;
    
    public ListReader(CopyOnWriteArrayList<String> list, String name) {
        this.sharedList = list;
        this.threadName = name;
    }
    
    @Override
    public void run() {
        Random random = new Random();
        for (int i = 0; i < 3; i++) {
            System.out.println(threadName + " reading list (size=" + sharedList.size() + "): " + sharedList);
            
            try {
                Thread.sleep(random.nextInt(150));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class MapWorker extends Thread {
    private ConcurrentHashMap<Integer, String> sharedMap;
    private String threadName;
    private int startId;
    
    public MapWorker(ConcurrentHashMap<Integer, String> map, String name, int startId) {
        this.sharedMap = map;
        this.threadName = name;
        this.startId = startId;
    }
    
    @Override
    public void run() {
        Random random = new Random();
        
        // Write operations
        for (int i = 0; i < 3; i++) {
            int key = startId + i;
            String value = threadName + "-Value-" + i;
            sharedMap.put(key, value);
            System.out.println(threadName + " put: Key=" + key + ", Value=" + value);
            
            try {
                Thread.sleep(random.nextInt(100));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        
        // Read operations
        for (int i = 0; i < 2; i++) {
            int key = random.nextInt(startId + 3);
            String value = sharedMap.get(key);
            System.out.println(threadName + " get: Key=" + key + ", Value=" + value);
            
            try {
                Thread.sleep(random.nextInt(100));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class LabTask3_ConcurrentDataStructures {
    public static void main(String[] args) {
        System.out.println("=== Lab Task 3: Concurrent Data Structures ===\n");
        
        // Part 1: CopyOnWriteArrayList demonstration
        System.out.println("--- Part 1: CopyOnWriteArrayList ---");
        CopyOnWriteArrayList<String> sharedList = new CopyOnWriteArrayList<>();
        
        ListWriter writer1 = new ListWriter(sharedList, "Writer-1");
        ListWriter writer2 = new ListWriter(sharedList, "Writer-2");
        ListReader reader1 = new ListReader(sharedList, "Reader-1");
        ListReader reader2 = new ListReader(sharedList, "Reader-2");
        
        writer1.start();
        writer2.start();
        reader1.start();
        reader2.start();
        
        try {
            writer1.join();
            writer2.join();
            reader1.join();
            reader2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("\nFinal List Size: " + sharedList.size());
        System.out.println("Final List: " + sharedList);
        
        // Part 2: ConcurrentHashMap demonstration
        System.out.println("\n--- Part 2: ConcurrentHashMap ---");
        ConcurrentHashMap<Integer, String> sharedMap = new ConcurrentHashMap<>();
        
        MapWorker worker1 = new MapWorker(sharedMap, "Worker-1", 0);
        MapWorker worker2 = new MapWorker(sharedMap, "Worker-2", 10);
        MapWorker worker3 = new MapWorker(sharedMap, "Worker-3", 20);
        
        worker1.start();
        worker2.start();
        worker3.start();
        
        try {
            worker1.join();
            worker2.join();
            worker3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("\nFinal Map Size: " + sharedMap.size());
        System.out.println("Final Map: " + sharedMap);
        
        System.out.println("\n✓ All concurrent operations completed successfully!");
    }
}
