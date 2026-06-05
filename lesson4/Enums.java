package lesson4;

enum Status{
  Running, Failed, Pending, Success
}
enum Laptop{
  Dell(2000), HP(1500), Apple(3000), Lenovo(1800), Surface;
  private int price;
  Laptop(){
    this.price = 0; // Default price for Surface
  }
  Laptop(int price){
    this.price = price;
  }
  public int getPrice() {
    return price;
  }
}
public class Enums {
  public static void main(String[] args) {
    Status s1 = Status.Running;
    Status s2 = Status.Failed;
    Status s3 = Status.Pending;
    Status s4 = Status.Success;

    System.out.println("Status 1: " + s1);
    System.out.println("Status 2: " + s2);
    System.out.println("Status 3: " + s3);
    System.out.println("Status 4: " + s4);

    System.out.println("Ordinal of " + s1 + ": " + s1.ordinal());
    System.out.println("Ordinal of " + s2 + ": " + s2.ordinal());
    System.out.println("Ordinal of " + s3 + ": " + s3.ordinal());
    System.out.println("Ordinal of " + s4 + ": " + s4.ordinal());

    Status[] s = Status.values();

    System.out.println("All statuses:");
    for(Status status: s){
      System.out.println(status + " at index " + status.ordinal());
    }

    switch(s3){
      case Running:
        System.out.println("Status is Running");
        break;
      case Failed:
        System.out.println("Status is Failed");
        break;
      case Pending:
        System.out.println("Status is Pending");
        break;
      case Success:
        System.out.println("Status is Success");
        break;
    }

    for(Laptop l: Laptop.values()){
      System.out.println(l + " costs $" + l.getPrice());
    }
  }
}
