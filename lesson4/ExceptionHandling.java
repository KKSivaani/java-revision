package lesson4;

public class ExceptionHandling {
  
  // Method with throws keyword - declares that it might throw an exception
  public static void validateAge(int age) throws IllegalArgumentException {
    if (age < 0) {
      throw new IllegalArgumentException("Age cannot be negative!"); // throw keyword
    }
    System.out.println("Valid age: " + age);
  }
  
  // Another method with throws
  public static int divide(int a, int b) throws ArithmeticException {
    if (b == 0) {
      throw new ArithmeticException("Cannot divide by zero!"); // throw keyword
    }
    return a / b;
  }
  
  // Method that throws custom exception
  public static void withdraw(double balance, double amount) throws InsufficientFundsException {
    if (amount > balance) {
      throw new InsufficientFundsException("Insufficient funds! Balance: " + balance + ", Requested: " + amount);
    }
    System.out.println("Withdrawal successful! Remaining balance: " + (balance - amount));
  }
  
  public static void main(String[] args) {
    
    // Example 1: Catching thrown exception from validateAge()
    try {
      validateAge(25);  // This will pass
      validateAge(-5);  // This will throw exception
    } catch (IllegalArgumentException e) {
      System.out.println("Caught exception: " + e.getMessage());
    }
    
    // Example 2: Catching thrown exception from divide()
    try {
      int result = divide(10, 2);
      System.out.println("Division result: " + result);
      
      result = divide(10, 0);  // This will throw exception
      System.out.println("Division result: " + result);
    } catch (ArithmeticException e) {
      System.out.println("Caught exception: " + e.getMessage());
    } finally {
      System.out.println("Finally block always executes.");
    }
    
    // Example 3: Catching custom exception
    try {
      withdraw(100, 50);    // This will pass
      withdraw(100, 150);   // This will throw custom exception
    } catch (InsufficientFundsException e) {
      System.out.println("Caught custom exception: " + e.getMessage());
    }
  }
}
