package lesson2;

class Student{
  int rollno;
  String name;
  int marks;
}

public class Arrays {
  public static void main(String[] args){
    int nums[] = new int[4];
    nums[0] = 3;
    nums[1] = 6;
    nums[2] = 7;
    nums[3] = 2;
    for(int i=0;i<nums.length;i++){
      System.out.println(nums[i]);
    }
    int num2[][]=new int[3][4];

    for(int i=0; i<num2.length;i++){
      for(int j=0;j<num2[i].length;j++){
        num2[i][j] = (int)(Math.random()*10);
      }
    }

    for(int i=0; i<num2.length;i++){
      for(int j=0;j<num2[i].length;j++){
        System.out.print(num2[i][j]+" ");
      }
      System.out.println();
    }

    //enhanced for loop
    for(int row[]: num2){
      for(int ele: row){
        System.out.print(ele+" ");
      }
      System.out.println();
    }

    int jagged[][] = new int[3][];
    jagged[0] = new int[3];
    jagged[1] = new int[4];
    jagged[2] = new int[2];
    for(int i=0;i<jagged.length;i++){
      for(int j=0;j<jagged[i].length;j++){
        jagged[i][j] = (int)(Math.random()*10);
      }
    }
    System.out.println("Jagged Array:");
    for(int row[]: jagged){
      for(int ele: row){
        System.out.print(ele+" ");
      }
      System.out.println();
    }

    Student s1 = new Student();
    s1.rollno = 101;
    s1.name = "Alice";  
    s1.marks = 85;
    Student s2 = new Student();
    s2.rollno = 102;    
    s2.name = "Bob";
    s2.marks = 90;
    Student s3 = new Student();
    s3.rollno = 103;
    s3.name = "Charlie";
    s3.marks = 78;

    Student students[] = new Student[3];
    students[0] = s1;
    students[1] = s2;
    students[2] = s3;

    for(int i=0;i<students.length;i++){
      System.out.println(students[i].name+" : "+students[i].rollno);
    }
    for(Student s: students){
      System.out.println(s.name+ " : "+s.rollno);
    }
  }
  
}
