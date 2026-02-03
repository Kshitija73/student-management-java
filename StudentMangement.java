import java.util.Scanner;

class StudentManagement {

    static Scanner sc = new Scanner(System.in);

    static int[] rollNo = new int[5];
    static String[] name = new String[5];
    static int[] marks = new int[5];
    static int count = 0;

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n------ STUDENT MANAGEMENT SYSTEM ------");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Calculate Average Marks");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    calculateAverage();
                    break;

                case 5:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

    static void addStudent() {
        if (count >= 5) {
            System.out.println("Student list is full!");
            return;
        }

        System.out.print("Enter Roll No: ");
        rollNo[count] = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Name: ");
        name[count] = sc.nextLine();

        System.out.print("Enter Marks: ");
        marks[count] = sc.nextInt();

        count++;
        System.out.println("Student added successfully!");
    }

    static void displayStudents() {
        if (count == 0) {
            System.out.println("No students to display!");
            return;
        }

        System.out.println("\nRoll No\tName\tMarks");
        for (int i = 0; i < count; i++) {
            System.out.println(rollNo[i] + "\t" + name[i] + "\t" + marks[i]);
        }
    }

    static void searchStudent() {
        if (count == 0) {
            System.out.println("No students available!");
            return;
        }

        System.out.print("Enter roll number to search: ");
        int r = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (rollNo[i] == r) {
                System.out.println("Student Found!");
                System.out.println("Name: " + name[i]);
                System.out.println("Marks: " + marks[i]);
                return;
            }
        }

        System.out.println("Student not found!");
    }

    static void calculateAverage() {
        if (count == 0) {
            System.out.println("No students available!");
            return;
        }

        int total = 0;
        for (int i = 0; i < count; i++) {
            total += marks[i];
        }

        double avg = (double) total / count;
        System.out.println("Average Marks: " + avg);
    }
}
