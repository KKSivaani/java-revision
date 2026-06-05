package lesson5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/*
    =========================================================
            COMPARABLE vs COMPARATOR FULL REVISION
    =========================================================

    Topics Covered:
    1. Comparable
    2. Comparator
    3. Collections.sort()
    4. List.sort()
    5. Lambda expressions
    6. Method references
    7. Comparator chaining
    8. Ascending & Descending sorting
*/

class Employee implements Comparable<Employee> {

    int id;
    String name;
    int salary;

    // Constructor
    Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    /*
        Comparable = Natural/default sorting

        compareTo() decides how objects should be sorted
        when Collections.sort(list) is used WITHOUT comparator.

        Here we are sorting by salary ascending.
    */
    @Override
    public int compareTo(Employee e) {

        // Ascending order
        return this.salary - e.salary;

        /*
            return negative -> current object smaller
            return positive -> current object bigger
            return 0        -> equal
        */
    }

    // Used while printing object
    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                '}' + "\n";
    }

    // Getter methods (used in method references)
    public int getSalary() {
        return salary;
    }

    public String getName() {
        return name;
    }
}

/*
    =========================================================
                    COMPARATOR CLASSES
    =========================================================
*/

/*
    Custom sorting by name
*/
class NameComparator implements Comparator<Employee> {

    @Override
    public int compare(Employee e1, Employee e2) {

        // String already implements Comparable
        return e1.name.compareTo(e2.name);
    }
}

/*
    Custom sorting by ID
*/
class IdComparator implements Comparator<Employee> {

    @Override
    public int compare(Employee e1, Employee e2) {

        return e1.id - e2.id;
    }
}

/*
    Custom sorting by salary descending
*/
class SalaryDescComparator implements Comparator<Employee> {

    @Override
    public int compare(Employee e1, Employee e2) {

        return e2.salary - e1.salary;
    }
}

public class ComparableComparatorExample {

    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee(3, "Rahul", 70000));
        employees.add(new Employee(1, "Amit", 50000));
        employees.add(new Employee(2, "Neha", 60000));
        employees.add(new Employee(5, "Zara", 50000));
        employees.add(new Employee(4, "Kiran", 80000));

        /*
            =====================================================
                    ORIGINAL LIST
            =====================================================
        */
        System.out.println("\nOriginal List:");
        System.out.println(employees);

        /*
            =====================================================
                    COMPARABLE EXAMPLE
            =====================================================

            Uses compareTo()

            Since Employee implements Comparable,
            Java knows default sorting = salary ascending.
        */
        Collections.sort(employees);

        System.out.println("\nComparable - Salary Ascending:");
        System.out.println(employees);

        /*
            =====================================================
                    COMPARATOR EXAMPLE
            =====================================================

            Custom sorting by name
        */
        Collections.sort(employees, new NameComparator());

        System.out.println("\nComparator - Name Ascending:");
        System.out.println(employees);

        /*
            =====================================================
                    COMPARATOR EXAMPLE
            =====================================================

            Custom sorting by ID
        */
        Collections.sort(employees, new IdComparator());

        System.out.println("\nComparator - ID Ascending:");
        System.out.println(employees);

        /*
            =====================================================
                    COMPARATOR EXAMPLE
            =====================================================

            Custom sorting by salary descending
        */
        Collections.sort(employees, new SalaryDescComparator());

        System.out.println("\nComparator - Salary Descending:");
        System.out.println(employees);

        /*
            =====================================================
                    LIST.SORT() + LAMBDA
            =====================================================

            Modern Java 8+ style

            Sort by salary ascending
        */
        employees.sort((e1, e2) -> e1.salary - e2.salary);

        System.out.println("\nList.sort() + Lambda - Salary Ascending:");
        System.out.println(employees);

        /*
            =====================================================
                    LAMBDA SORTING
            =====================================================

            Sort by name ascending
        */
        employees.sort((e1, e2) ->
                e1.name.compareTo(e2.name));

        System.out.println("\nLambda - Name Ascending:");
        System.out.println(employees);

        /*
            =====================================================
                    METHOD REFERENCE
            =====================================================

            Cleaner modern Java style

            Equivalent to:
            (e1, e2) -> e1.getSalary() - e2.getSalary()
        */
        employees.sort(Comparator.comparing(Employee::getSalary));

        System.out.println("\nMethod Reference - Salary Ascending:");
        System.out.println(employees);

        /*
            =====================================================
                    REVERSE ORDER
            =====================================================
        */
        employees.sort(
                Comparator.comparing(Employee::getSalary)
                        .reversed()
        );

        System.out.println("\nMethod Reference - Salary Descending:");
        System.out.println(employees);

        /*
            =====================================================
                    COMPARATOR CHAINING
            =====================================================

            First sort by salary
            If salary same -> sort by name
        */
        employees.sort(
                Comparator.comparing(Employee::getSalary)
                        .thenComparing(Employee::getName)
        );

        System.out.println("\nComparator Chaining:");
        System.out.println(employees);

        /*
            =====================================================
                    EXPLICIT TYPE IN LAMBDA
            =====================================================

            Usually Java infers types automatically.

            But explicit typing is also valid.
        */
        employees.sort(
                (Employee e1, Employee e2) ->
                        e1.salary - e2.salary
        );

        System.out.println("\nExplicit Lambda Types:");
        System.out.println(employees);

        /*
            =====================================================
                    IMPORTANT NOTES
            =====================================================

            Comparable:
            - Natural/default sorting
            - compareTo()
            - Inside class
            - Only one default sorting

            Comparator:
            - Custom sorting
            - compare()
            - Outside class
            - Multiple sorting possible

            Modern preference:
            - List.sort()
            - Lambdas
            - Method references
        */
    }
}

