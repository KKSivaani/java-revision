package lesson4;

class A extends Thread {
  @Override
  public void run() {
    for (int i = 0; i < 5; i++) {
      System.out.println("Running in class A: " + i);
    }
  }
}
class B extends Thread {
  @Override
  public void run() {
    for (int i = 0; i < 5; i++) {
      System.out.println("Running in class B: " + i);
    }
  }
}
public class ThreadsExample {
  public static void main(String[] args) {
    A a = new A();
    B b = new B();
    a.start(); // Start thread A
    b.start(); // Start thread B
  }
  
}
