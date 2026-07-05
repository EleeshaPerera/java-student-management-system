import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager sm = new StudentManager();

        while (true) {

            System.out.println("\n1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("ID: ");
                int id = sc.nextInt();

                System.out.print("Name: ");
                String name = sc.next();

                System.out.print("Age: ");
                int age = sc.nextInt();

                sm.addStudent(new Student(id, name, age));
                System.out.println("Added Successfully");
            }

            else if (choice == 2) {
                sm.viewStudents();
            }

            else if (choice == 3) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sm.searchStudent(id);
            }

            else if (choice == 4) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sm.deleteStudent(id);
            }

            else if (choice == 5) {
                break;
            }
        }
    }
}