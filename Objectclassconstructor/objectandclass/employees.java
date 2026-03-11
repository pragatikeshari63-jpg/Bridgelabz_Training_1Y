class Employee {
    String name;
    int id;
    double salary;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Salary: " + salary);
    }
}

public class employees {
    public static void main(String[] args) {
        Employee e = new Employee();

        e.name = "Rahul";
        e.id = 101;
        e.salary = 50000;

        e.display();
    }
}