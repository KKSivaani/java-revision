package lesson5;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/*
    =========================================================
                LOCAL VARIABLE TYPE INFERENCE
                           (var)
    =========================================================

    Introduced in Java 10

    IMPORTANT:
    - Java is STILL statically typed
    - Compiler infers type at compile time
    - var is ONLY for local variables

    Good Usage:
    - obvious types
    - long generic types
    - streams
    - temporary local variables

    Bad Usage:
    - unclear variable meaning
    - excessive use
    - reducing readability
*/

class Employee {

    int id;
    String name;
    int salary;
    // var metaData = "Some info"; //  error: 'var' is not allowed here. Local variable type inference is only allowed for local variables inside methods.

    Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getSalary() {
        return salary;
    }

    public String getName() {
        return name;
    }
}

public class VarExamples {

    public static void main(String[] args) {

        /*
            =====================================================
                            GOOD USAGE
            =====================================================
        */

        // GOOD: Type is obvious
        var name = "Rahul";

        // Compiler infers:
        // String name = "Rahul";

        System.out.println(name);



        // GOOD: Primitive type obvious
        var age = 25;

        // Compiler infers:
        // int age = 25;

        System.out.println(age);



        // GOOD: Long generic types become cleaner
        var employeeMap =
                new HashMap<String, List<Employee>>();

        /*
            Instead of:

            HashMap<String, List<Employee>> employeeMap =
                    new HashMap<>();
        */

        System.out.println(employeeMap);



        // GOOD: Streams become much cleaner
        var employees = new ArrayList<Employee>();

        employees.add(new Employee(1, "Rahul", 50000));
        employees.add(new Employee(2, "Amit", 70000));
        employees.add(new Employee(3, "Neha", 40000));



        var highSalaryEmployees =
                employees.stream()
                         .filter(e -> e.salary > 50000)
                         .toList();

        System.out.println(highSalaryEmployees);



        // GOOD: Loop variable
        var nums = List.of(1,2,3,4,5);

        for(var n : nums) {
            System.out.println(n);
        }



        /*
            =====================================================
                        TYPE IS STILL FIXED
            =====================================================
        */

        var x = 10;
        System.out.println(x);

        // Compiler infers:
        // int x = 10;

        // x = "Rahul";
        // ❌ ERROR

        /*
            Java is NOT dynamically typed.

            Once inferred:
            x becomes int permanently.
        */



        /*
            =====================================================
                            BAD USAGE
            =====================================================
        */

        // BAD: Meaning unclear
        var data = fetchData();
        System.out.println(data);

        /*
            Problem:
            What is data?

            String?
            List?
            Employee?
            Map?

            Hard to understand quickly.
        */



        // BETTER:
        List<Employee> employeeData = fetchData();
        System.out.println(employeeData);



        /*
            =====================================================
                    BAD: OVERUSING var
            =====================================================
        */

        var a = 10;
        var b = 20;
        var c = a + b;
        System.out.println(c);

        /*
            Small examples okay.

            But excessive var usage in large methods
            reduces readability.
        */



        /*
            =====================================================
                    NOT ALLOWED EXAMPLES
            =====================================================
        */

        // var y;
        // ❌ ERROR

        /*
            Compiler cannot infer type.
        */



        // var z = null;
        // ❌ ERROR

        /*
            Compiler cannot determine type from null.
        */



        /*
            =====================================================
                    STREAMS + var (REAL PROJECT STYLE)
            =====================================================
        */

        var result =
                employees.stream()
                         .filter(e -> e.salary > 40000)
                         .map(Employee::getName)
                         .sorted()
                         .toList();

        System.out.println(result);



        /*
            =====================================================
                        WHEN TO USE var
            =====================================================

            USE:
            ✅ obvious types
            ✅ streams
            ✅ long generic types
            ✅ local temporary variables

            AVOID:
            ❌ unclear variables
            ❌ excessive usage
            ❌ reducing readability
        */
    }

    /*
        Dummy method for examples
    */
    static List<Employee> fetchData() {

        return List.of(
                new Employee(1, "Rahul", 50000),
                new Employee(2, "Amit", 70000)
        );
    }
}


