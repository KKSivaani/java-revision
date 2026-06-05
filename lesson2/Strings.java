package lesson2;

public class Strings {
  public static void main(String args[]) {
    // String name = new String("Sivaani");
    // System.out.println("Hello " + name);
    // System.out.println(name.charAt(2));
    // System.out.println(name.concat(" Kadiyam"));

    // String n1 = "My";
    // String n2 = "My";
    // System.out.println(n1 == n2);
    // System.out.println(n1.hashCode());
    // System.out.println(n2.hashCode());
    // System.out.println(n1.hashCode() == n2.hashCode());
    // n2 = n2 + " name is Sivaani";
    // System.out.println(n1 == n2);
    // System.out.println(n1.hashCode());
    // System.out.println(n2.hashCode());
    // System.out.println(n1.hashCode() == n2.hashCode());

    //StringBuffer is mutable and thread safe
    StringBuffer sb = new StringBuffer("Sivaani");
    System.out.println(sb);
    System.out.println(sb.capacity());
    StringBuffer emptySB = new StringBuffer();
    System.out.println(emptySB);
    System.out.println(emptySB.capacity());
    System.out.println(sb.length());
    sb.append(" Kadiyam");
    System.out.println(sb);
    String str = sb.toString();
    System.out.println(str);
    sb.reverse();
    System.out.println(sb);
    sb.reverse();
    sb.deleteCharAt(0);
    System.out.println(sb);
    sb.insert(0,"S");
    System.out.println(sb);
  }
}
