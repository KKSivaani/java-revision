package lesson4;

@FunctionalInterface
interface A {
  void show(int i); // Abstract method (implicitly public and abstract)
}

@FunctionalInterface
interface B{
  int add(int a, int b); // Abstract method (implicitly public and abstract)
}

public class FunctionalInterfaces {
  public static void main(String[] args) {
    A a = new A() {
      public void show(int i) {
        System.out.println("In anonymous class "+i);
      }
    };
    a.show(1);
    // Using lambda expression to implement the functional interface
    A a1 =  i -> {
      System.out.println("In lambda expression "+i);
    };
    a1.show(2);

    B b = new B(){
      public int add(int a , int b){
        return a+b;
      }
    };
    System.out.println("In anonymous class: " + b.add(3, 4));

    B b1 = (x,y)->x+y; // Using lambda expression to implement the functional interface
    System.out.println("In lambda expression: " + b1.add(5, 6));

   
  }

}
