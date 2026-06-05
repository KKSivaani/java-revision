package lesson1;
class Loops{
  public static void main(String[] args){
    // while loop
    int i = 1;
    while(i<=5){
      System.out.println("Hi "+i);
      i++;
    }
    System.out.println("Bye "+i);
    // do while loop
    int j=6;
    do{
      System.out.println("Hello "+j);
      j++;
    }while(j<=5);

    // for loop
    for (int k=5; k>0;k--){
      System.out.println("Welcome "+k);
    }
  }
}
