package lesson3;

class A {
  public A(){
    System.out.println("In A");
  }
  public A(int n){
    System.out.println("In A with int parameter: " + n);
  }
}

class B extends A {
  public B(){
    super(4);
    System.out.println("In B");
  }
  public B(int n){
    //super();
    //this();
    System.out.println("In B with int parameter: " + n);
  }
}

class ThisNSuper {
  public static void main(String[] args) {
    B b = new B();
    B b2 = new B(5);
  }

}
