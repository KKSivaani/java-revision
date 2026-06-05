package lesson5;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
// import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class CollectionInterface {
  public static void main(String[] args) {

    //ArrayList implements the List interface, which is a subtype of the Collection interface. The List interface allows for ordered collections that can contain duplicate elements. ArrayList is a resizable array implementation of the List interface.
    List<Integer> nums = new ArrayList<Integer>();
    nums.add(1);
    nums.add(2);  
    nums.add(3);
    nums.add(0);
    System.out.println("Collection: " + nums);
    for(int n : nums) {
      System.out.println("Number: " + n);
    }
    System.out.println("Size of collection: " + nums.size());
    System.out.println("Does collection contain 2? " + nums.contains(2));
    System.out.println(nums.get(2));
    System.out.println(nums.indexOf(2));

    // Set is a collection that does not allow duplicate elements. HashSet is an implementation of the Set interface that uses a hash table for storage. It does not maintain any order of the elements.
    Set<Integer> numSet = new HashSet<Integer>();
    numSet.add(11);
    numSet.add(33);
    numSet.add(24);
    numSet.add(24); // Duplicate, will not be added
    System.out.println("Set: " + numSet);

    //TreeSet is an implementation of the Set interface that uses a red-black tree for storage. It maintains the elements in sorted order and does not allow duplicates. TreeSet is part of the Java Collections Framework and provides efficient operations for adding, removing, and searching elements.
    Set<Integer> treeSet = new TreeSet<Integer>();
    treeSet.add(11);
    treeSet.add(33);
    treeSet.add(24);
    treeSet.add(24); // Duplicate, will not be added
    System.out.println("TreeSet: " + treeSet);

    Iterator<Integer> iterator = treeSet.iterator();

    while(iterator.hasNext()){
      System.out.println(iterator.next());
    }

    // Collection is the root interface in the Java Collections Framework. It represents a group of objects, known as elements. The Collection interface provides basic operations for adding, removing, and querying elements in a collection. It is extended by various subinterfaces such as List, Set, and Queue, which provide more specific behaviors for different types of collections. The Collection interface does not allow duplicate elements and does not maintain any specific order of the elements.

    //Map is a collection that maps keys to values. It does not allow duplicate keys, but it can have duplicate values. The Map interface provides methods for adding, removing, and querying key-value pairs. Common implementations of the Map interface include HashMap, TreeMap, and LinkedHashMap.

    Map<String, Integer> students = new HashMap<String, Integer>();
    students.put("Alice", 85);
    students.put("Bob", 90);  
    students.put("Charlie", 78);
    System.out.println("Map: " + students); 
    students.put("Alice", 95); // Update Alice's grade
    System.out.println("Map: " + students); 
    System.out.println("Grade for Alice: " + students.get("Alice"));
    System.out.println("Does map contain key 'Bob'? " + students.containsKey("Bob"));
    System.out.println(students.keySet()); // Get all keys
    System.out.println(students.values()); // Get all values

    for(String key : students.keySet()){
      System.out.println(key + " : "+ students.get(key));
    }

  }
  
}
