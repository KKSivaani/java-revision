package lesson3;

class Laptop {
  String name;
  int price;
  public Laptop(String name, int price) {
    this.name = name;
    this.price = price;
  }
  
  @Override
  public String toString() {
    return "Laptop [name=" + name + ", price=" + price + "]";
  }

  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + ((name == null) ? 0 : name.hashCode());
    result = prime * result + price;
    return result;
  }
  @Override
  public boolean equals(Object obj) {
    if (this == obj)
      return true;
    if (obj == null)
      return false;
    if (getClass() != obj.getClass())
      return false;
    Laptop other = (Laptop) obj;
    if (name == null) {
      if (other.name != null)
        return false;
    } else if (!name.equals(other.name))
      return false;
    if (price != other.price)
      return false;
    return true;
  } 
  
}

public class ObjectMethods {
  public static void main(String[] args) {
    Laptop l1 = new Laptop("Dell", 50000);
    Laptop l2 = new Laptop("Dell", 50000);
    System.out.println("Laptop l1: " + l1);
    System.out.println("Laptop l2: " + l2);
    System.out.println("HashCode of l1: " + l1.hashCode());
    System.out.println("HashCode of l2: " + l2.hashCode());
    System.out.println("l1 equals l2: " + l1.equals(l2));
  }
  
}
