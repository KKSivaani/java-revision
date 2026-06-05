package lesson5;

import java.util.List;
import java.util.Optional;

public class OptionalExample {
  public static void main(String[] args) {
    List<String> names = List.of("Alice", "Bob", "Charlie");
    String name = names.stream().filter(str->str.contains("x")).findFirst().orElse("Not found");
    System.out.println(name);
    Optional<String> optionalName = names.stream().filter(str->str.contains("x")).findFirst();
    System.out.println(optionalName.orElse("Not found"));
     if(optionalName.isPresent()){
       System.out.println("Found: " + optionalName.get());
     } else {
       System.out.println("Not found");
     }
  }
}
