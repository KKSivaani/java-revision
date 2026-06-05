package lesson5;

/*
    =========================================================
                        RECORDS IN JAVA
    =========================================================

    Introduced properly in Java 16

    Records are used for:
    - immutable data classes
    - DTOs
    - API request/response objects
    - reducing boilerplate code

    Java automatically generates:
    - constructor
    - getters/accessors
    - toString()
    - equals()
    - hashCode()

*/




// =========================================================
//                  NORMAL CLASS (OLD STYLE)
// =========================================================

/*
    Before records,
    we had to write lots of boilerplate code.
*/

class OldEmployee {

    private final int id;
    private final String name;
    private final int salary;

    public OldEmployee(int id, String name, int salary) {

        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getSalary() {
        return salary;
    }

    @Override
    public String toString() {

        return "OldEmployee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }
}




// =========================================================
//                      RECORD VERSION
// =========================================================

/*
    Same thing in ONE LINE.

    Java automatically generates:
    - constructor
    - accessors
    - equals()
    - hashCode()
    - toString()
*/

record Employee(
        int id,
        String name,
        int salary
) {

    /*
        Records can have methods
    */
    void display() {

        System.out.println(
                name + " earns " + salary
        );
    }



    /*
        Compact Constructor

        Used for validation
    */
    public Employee {

        if(id <= 0) {

            throw new IllegalArgumentException(
                    "Id must be positive"
            );
        }

        if(salary < 0) {

            throw new IllegalArgumentException(
                    "Salary cannot be negative"
            );
        }
    }
}




// =========================================================
//              RECORD IMPLEMENTING INTERFACE
// =========================================================

interface Printable {

    void print();
}



/*
    Records CAN implement interfaces
*/

record Student(
        int id,
        String name
) implements Printable {

    @Override
    public void print() {

        System.out.println(
                "Student: " + name
        );
    }
}




// =========================================================
//                      MAIN CLASS
// =========================================================

public class RecordExample {

    public static void main(String[] args) {

        /*
            =====================================================
                    CREATING RECORD OBJECT
            =====================================================
        */

        Employee e1 =
                new Employee(
                        1,
                        "Rahul",
                        50000
                );



        /*
            =====================================================
                    ACCESSING VALUES
            =====================================================

            IMPORTANT:
            Records DO NOT use getter naming.

            Use:
            e1.id()
            e1.name()

            NOT:
            getId()
            getName()
        */

        System.out.println(e1.id());

        System.out.println(e1.name());

        System.out.println(e1.salary());



        /*
            =====================================================
                    toString() AUTO GENERATED
            =====================================================
        */

        System.out.println(e1);

        /*
            Output similar to:

            Employee[id=1, name=Rahul, salary=50000]
        */



        /*
            =====================================================
                    equals() AUTO GENERATED
            =====================================================
        */

        Employee e2 =
                new Employee(
                        1,
                        "Rahul",
                        50000
                );



        System.out.println(
                e1.equals(e2)
        );

        /*
            true

            Because records automatically compare fields.
        */



        /*
            =====================================================
                    CUSTOM METHOD
            =====================================================
        */

        e1.display();



        /*
            =====================================================
                    RECORD IMPLEMENTING INTERFACE
            =====================================================
        */

        Student s1 =
                new Student(
                        101,
                        "Neha"
                );

        s1.print();



        /*
            =====================================================
                    IMMUTABILITY
            =====================================================
        */

        /*
            ❌ INVALID

            e1.id = 10;

            Records are immutable.
            Fields are final internally.
        */



        /*
            =====================================================
                    RECORDS ARE FINAL
            =====================================================
        */

        /*
            ❌ INVALID

            class Manager extends Employee {

            }

            Records cannot be extended.
        */



        /*
            =====================================================
                    IMPORTANT MEMORY POINTS
            =====================================================

            Record:
            -------
            - immutable
            - concise data class
            - auto-generated methods
            - final
            - cannot extend classes
            - can implement interfaces

        */
    }
}

