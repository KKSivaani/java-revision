package lesson4;

class Outer {
  private int var = 10;
  class Inner {
    void display() {
      System.out.println("In Inner class, var = " + var); // Accessing outer class variable
    }
  }
}

class AnotherOuter {
  private static int var = 20;
  void show() {
    System.out.println("In AnotherOuter class");
  }
  static class StaticInner {
    void display() {
      // show(); // This will cause a compile-time error because static inner classes cannot access non-static members of the outer class
      System.out.println("In StaticInner class, var = " + var); // Accessing outer class variable
    }
  }
}

class LocalInner {
  void method() {
    class LocalInnerClass {
      void display() {
        System.out.println("In LocalInnerClass");
      }
    }
    LocalInnerClass localObj = new LocalInnerClass();
    localObj.display();
  }
}

class AnonymousInner {
  void show(){
    System.out.println("In AnonymousInner class");
  }
}

abstract class AbstractInner {
  abstract void display();
}

public class InnerClasses {
  public static void main(String[] args) {
    Outer outerObj = new Outer();
    //outerObj.display(); // This will cause a compile-time error because the display method is in the Inner class, not the Outer class

    Outer.Inner innerObj = outerObj.new Inner(); // Creating an instance of the Inner class
    innerObj.display(); // Calling the display method of the Inner class

    AnotherOuter.StaticInner staticInnerObj = new AnotherOuter.StaticInner(); // Creating an instance of the StaticInner class
    staticInnerObj.display(); // Calling the display method of the StaticInner class

    LocalInner localInnerObj = new LocalInner();
    localInnerObj.method();

    AnonymousInner anonymousInnerObj = new AnonymousInner(){
      void show(){
        System.out.println("In AnonymousInner class - overridden show method");
      }
    };
    anonymousInnerObj.show();

    AbstractInner abstractInnerObj = new AbstractInner(){
      void display() {
        System.out.println("In AbstractInner class - implemented display method");
      }
    };
    abstractInnerObj.display();
  }
}
