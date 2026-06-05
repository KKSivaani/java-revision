package lesson1;
class Conditional {
  public static void main(String[] args) {
    int x = 8;
    if (x > 10) {
      System.out.println("Hello");
    } else if (x > 5) {
      System.out.println("Hi");
    } else {
      System.out.println("Bye");
    }
    int n = 5;
    String result = (n % 2 == 0) ? "Even" : "Odd";
    System.out.println(result);

    int day = 3;

    switch (day) {
      case 1:
        System.out.println("Monday");
        break;
      case 2:
        System.out.println("Tuesday");
        break;
      case 3:
        System.out.println("Wednesday");
        break;
      case 4:
        System.out.println("Thursday");
        break;
      case 5:
        System.out.println("Friday");
        break;
      case 6:
        System.out.println("Saturday");
        break;
      case 7:
        System.out.println("Sunday");
        break;
      default:
        System.out.println("Invalid day");
    }

  }
}
