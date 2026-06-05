package lesson4;

interface A{
  int x = 10; // This is a public static final variable (constant)
  void methodA(); // Abstract method (implicitly public and abstract)
  void methodB(); // Abstract method (implicitly public and abstract)
}
class B implements A{
  @Override
  public void methodA() {
    System.out.println("Implementing methodA in class B");
  }
  @Override
  public void methodB() {
    System.out.println("Implementing methodB in class B");
  }
}

public class Interfaces {
  public static void main(String[] args) {
    B b = new B();
    b.methodA();
    b.methodB();
  }
  
}
