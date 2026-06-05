package lesson5;

import java.util.ArrayList;
import java.util.List;

class Student {
    String name;
    int age;

    public Student() {
    }

    public Student(String name) {
      this.name = name;
    }

    Student(String name, int age) {
        this.name = name;
        this.age = age;
     }

     

     public String getName() {
      return name;
    }

    public void setName(String name) {
      this.name = name;
    }

    public int getAge() {
      return age;
    }

    public void setAge(int age) {
      this.age = age;
    }

     @Override
     public String toString() {
         return "Student{" +
                 "name='" + name + '\'' +
                 ", age=" + age +
                 '}' + "\n";
    }
}


public class MethodReferenceExample {
  public static void main(String[] args) {
    // Using a method reference to print each element in the list
    List<String> names = List.of("Alice", "Bob", "Charlie");
    names.forEach(System.out::println); // Method reference to println
    names.stream().map(String::toUpperCase).forEach(System.out::println);

    List<Student> students = new ArrayList<>();
    students = names.stream().map(Student::new).toList();
    students.forEach(System.out::println);

  }
  
}
