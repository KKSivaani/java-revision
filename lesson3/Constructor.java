package lesson3;


class Person {
  private int age;
  private String name;

  public Person(){ // default constructor
    age = 24;
    name = "Sivaani";
  }

  public Person(int age, String name){ // parameterized constructor
    this.age = age;
    this.name = name;
  }

  public int getAge() {
    return age;
  }

  public void setAge(int age) {
    this.age = age;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

}

public class Constructor {
  public static void main(String[] args) {
    Person h1 = new Person();
    Person h2 = new Person(25, "Kadiyam");
    // h1.setAge(24);
    // h1.setName("Sivaani");
    System.out.println(h1.getName() + " : " + h1.getAge());
    System.out.println(h2.getName() + " : " + h2.getAge());
  }

}
