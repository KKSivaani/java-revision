package lesson5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Streams {
  public static void main(String[] args) {
    List<Integer> nums = Arrays.asList(9, 2, 3, 4, 6, 7, 8, 10, 1, 5);
    System.out.println("Original List: " + nums);
    nums.forEach(n -> System.out.println(n));
    Stream<Integer> numStream = nums.stream();
    System.out.println("Stream created from List: " + numStream);
    numStream.forEach(n -> System.out.println(n));
    // numStream.forEach(n->System.out.println(n)); // This will throw an exception
    Stream<Integer> evenNumbers = nums.stream().filter(n -> n % 2 == 0);
    evenNumbers.forEach(n -> System.out.println(n));
    Stream<Integer> doubledNumbers = nums.stream().map(n -> n * 2);
    doubledNumbers.forEach(n -> System.out.println(n));

    long count = nums.stream().count(); // 10
    System.out.println("Count: " + count);
    int max = nums.stream().max(Integer::compareTo).get(); // 10
    System.out.println("Max: " + max);
    boolean hasEven = nums.stream().anyMatch(n -> n % 2 == 0); // true
    System.out.println("Has even number: " + hasEven);
    List<Integer> evens = nums.stream()
        .filter(n -> n % 2 == 0)
        .collect(Collectors.toList());
    System.out.println("Even numbers: " + evens);

    int result = nums.stream().filter(n -> n % 2 == 0).map(n -> n * 2).reduce(0, (a, b) -> a + b);
    System.out.println("Result of filter-map-reduce: " + result);

    nums.stream()
        .filter(n -> n % 2 == 0)
        .map(n -> n / 2)
        .sorted((a, b) -> b - a)
        .forEach(n -> System.out.println(n));

    int size = 10_000;
    List<Integer>  hugeData = new ArrayList<>(size);
    Random rand = new Random();
    for (int i=0;i<size;i++){
      hugeData.add(rand.nextInt(100));
    }
    int sum = hugeData.stream().map(n->n*2).reduce(0,(a,b)->a+b);
    long startTime = System.currentTimeMillis();
    int sum2 = hugeData.stream().map(i->i*2).mapToInt(i->i).sum();
    long endTime = System.currentTimeMillis();
    System.out.println("Time taken using mapToInt normal stream: " + (endTime - startTime) + " ms");
    long startTimeParallel = System.currentTimeMillis();
    int sum3 = hugeData.parallelStream().map(i->i*2).mapToInt(i->i).sum();
    long endTimeParallel = System.currentTimeMillis();
    System.out.println("Time taken using parallelStream: " + (endTimeParallel - startTimeParallel) + " ms");
    System.out.println("Sum of doubled even numbers: " + sum);
    System.out.println("Sum of doubled even numbers (using mapToInt): " + sum2);
    System.out.println("Sum of doubled even numbers (using parallelStream): " + sum3);
  }

}
