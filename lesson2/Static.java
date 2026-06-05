package lesson2;

class Mobile{
  String brand;
  int price;
  static String name;
  public void show(){
    System.out.println(brand+" : "+price+" : "+name);
  }
  public static void showName(){
    System.out.println(name);
  }
}

public class Static {
  public static void main(String args[]) {
    Mobile m1 = new Mobile();
    m1.brand = "Apple";
    m1.price = 100000;
    Mobile.name = "iPhone 14 Pro Max";
    m1.show();

    Mobile m2 = new Mobile();
    m2.brand = "Samsung";
    m2.price = 90000;
    Mobile.name = "Galaxy S23 Ultra";
    m2.show();
    m1.show();

    Mobile.showName();
  }
  
}
