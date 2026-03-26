import java.util.ArrayList;
import java.util.Scanner;
interface Workable {
    void work(); 
}

class Employee implements Workable{
    protected String name;

    public Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void work(){
        System.out.println(name + " is working");
    }
}
class Developer extends Employee {
    private String language;

    public Developer(String name, String language){
        super(name);
        this.language = language;
    }
    @Override 
    public void work(){
        System.out.println(name + " is writing code on " + language);
    }
}
class Manager extends Employee {
    private int teamSize;

    public Manager(String name, int teamSize){
        super(name);
        this.teamSize = teamSize;
    }
    @Override 
    public void work(){
        System.out.println(name + " is managing a team of" + teamSize + " people");
    }
}

public class Main {
    static ArrayList<Employee> employees = new ArrayList<>();
    public static void addEmployee(Scanner sc){
        System.out.println("Name: ");
        String name = sc.nextLine();

        System.out.println("Choose type: 1 — Developer, 2 — Manager");
        int type = sc.nextInt();
        sc.nextLine();

        if (type == 1){
            System.out.println("Language: ");
            String language = sc.nextLine();
            employees.add(new Developer(name, language));
        } else {
            System.out.println("Team size: ");
            int teamSize = sc.nextInt();
            sc.nextLine();
            employees.add(new Manager(name, teamSize));
        }
        System.out.println("Employee added");
    }
    public static void showEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees");
            return;
        }
        for (Employee e : employees) {
            System.out.println("Name: " + e.getName());
            e.work();
        }
    }
    public static void findEmployee(Scanner sc) {
        System.out.println("Name to search: ");
        String name = sc.nextLine();

        for (Employee e : employees) {
            if (e.getName().equalsIgnoreCase(name)){
                System.out.println("Found: ");
                e.work();
                return;
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1 — Add employee");
            System.out.println("2 — Show employees");
            System.out.println("3 — Find employee");
            System.out.println("0 — Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addEmployee(sc);
                    break;
                case 2:
                    showEmployees();
                    break;
                case 3: 
                    findEmployee(sc);
                    break;
                case 0: 
                    return;
                default:
                    System.out.println("Enter 1-3");
            }
        }
    }
}