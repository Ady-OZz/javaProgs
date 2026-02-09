class Person{
    String name;

    Person(String name) {
        this.name=name;
    }

    void show() {
        System.out.println("Name:" +name);
    }
}

class Employee extends Person {
    int empId;

    Employee(String name,int empId) {
        super(name);
        this.empId=empId;
    }

    void show() {
        super.show();
        System.out.println("Employee ID:"+ empId);
    }
}

public class SuperExample{
    public static void main(String args[]) {
        Employee e=new Employee("Afifa",33 );
        e.show();
    }
}