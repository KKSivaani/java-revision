package lesson3;

final class Calc{
  public void show() {
    System.out.println("In Calc");
  }
  public void add(int a, int b){
    System.out.println("In Calc: " + (a + b));
  }

}

//class AdvancedCalc extends Calc {
  // This will cause a compile-time error because Calc is a final class and cannot be subclassed
  // public void show() {
  //   System.out.println("In AdvancedCalc");
  // }
//}

class A{
  final void display(){
    System.out.println("In A");
  }
}
class B extends A{
  // This will cause a compile-time error because the display method in class A is final and cannot be overridden
  // void display(){
  //   System.out.println("In B");
  // }
}

public class Final {
  public static void main(String[] args) {
    final int num = 5;
    System.out.println("The value of num is: " + num);
    // num = 10; // This will cause a compile-time error because num is final and cannot be reassigned
    Calc obj = new Calc();
    obj.show();
    obj.add(3, 4);
  }
}