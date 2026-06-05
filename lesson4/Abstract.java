package lesson4;

abstract class Animal{
  //abstract private void sound(); //abstract method cannot be private, final, or static. It must be implemented by subclasses.
  abstract void sound(); // Abstract method (does not have a body)
  void eat() {
    System.out.println("Animal is eating");
  }
}

class Dog extends Animal{
  @Override
  void sound() {
    System.out.println("Dog barks");
  }
  
}

public class Abstract {

  public static void main(String[] args) {
    // Animal a = new Animal(); // This will cause a compile-time error because you cannot instantiate an abstract class
    Animal d = new Dog();
    d.sound();
    d.eat();
  }
  
}
