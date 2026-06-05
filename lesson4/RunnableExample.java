package lesson4;

class A implements Runnable {
  @Override
  public void run() {
    for (int i = 0; i < 5; i++) {
      System.out.println("Running in class A: " + i);
    }
  }
}
class B implements Runnable {
  @Override
  public void run() {
    for (int i = 0; i < 5; i++) {
      System.out.println("Running in class B: " + i);
    }
  }
}

public class RunnableExample {
  public static void main(String[] args) {
    Runnable a = new A();
    Runnable b = new B();
    Thread threadA = new Thread(a);
    Thread threadB = new Thread(b);
    threadA.start();
    threadB.start();

    Runnable c = new Runnable() {
      @Override
      public void run() {
        for (int i = 0; i < 5; i++) {
          System.out.println("C Running in anonymous Runnable: " + i);
        }
      }
    };
    Runnable d = () -> {
      for (int i = 0; i < 5; i++) {
        System.out.println("D Running in lambda Runnable: " + i);
      }
    };
    Thread threadC = new Thread(c);
    Thread threadD = new Thread(d);
    threadC.start();
    threadD.start();

  }
  
}
