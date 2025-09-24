

import java.util.ArrayList;
import java.util.Scanner;

public class Student {
	int Id;
	String Name;
	int Marks;
	
	
	Student(int Id, String Name, int Marks) {
        this.Id = Id;
        this.Name = Name;
        this.Marks = Marks;
	
	
	}
	
	public String toString() {
        return "ID: " + Id + " | Name: " + Name + " | Marks: " + Marks;
    }
	

public class StudentMangement {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n==== Student Management ====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter ID: ");
                    int Id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String Name = sc.nextLine();
                    System.out.print("Enter Marks: ");
                   int Marks = sc.nextInt();
                    students.add(new Student(Id, Name, Marks));
                    System.out.println(" Student Added.");
                }

                case 2 -> {
                    if (students.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        for (Student s : students) {
                            System.out.println(s);
                        }
                    }
                }

                case 3 -> {
                    System.out.print("Enter ID to update: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    boolean found = false;
                    for (Student s : students) {
                        if (s.Id == id) {
                            System.out.print("Enter new name: ");
                            s.Name = sc.nextLine();
                            System.out.print("Enter new marks: ");
                            s.Marks = sc.nextInt();
                            System.out.println(" Student Updated.");
                            found = true;
                            break;
                        }
                    }
                    if (!found) System.out.println(" Student not found.");
                }

                case 4 -> {
                    System.out.print("Enter ID to delete: ");
                    int id = sc.nextInt();
                    boolean removed = students.removeIf(s -> s.Id == id);
                    if (removed) {
                        System.out.println(" Student Deleted.");
                    } else {
                        System.out.println(" Student not found.");
                    }
                }

                case 5 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 5);

     
    }
}


}