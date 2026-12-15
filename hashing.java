
import java.util.*;

class Student {
    String USN, Name, Branch;
    double CGPA;

    Student(String USN, String Name, String Branch, double CGPA) {
        this.USN = USN;
        this.Name = Name;
        this.Branch = Branch;
        this.CGPA = CGPA;
    }

    void display() {
        System.out.println("USN    : " + USN);
        System.out.println("Name   : " + Name);
        System.out.println("Branch : " + Branch);
        System.out.println("CGPA   : " + CGPA);
        System.out.println("-------------------------");
    }
}

public class hashing {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();
        HashMap<String, Student> studentMap = new HashMap<>();

        int choice;
        String usn, name, branch;
        double cgpa;

        do {
            System.out.println("\n===== COLLEGE PLACEMENT REGISTRATION =====");
            System.out.println("1. Register Student");
            System.out.println("2. Search Student by USN");
            System.out.println("3. Remove Student Record");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter USN: ");
                    usn = sc.nextLine();

                    if (studentMap.containsKey(usn)) {
                        System.out.println("Student already registered!");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    name = sc.nextLine();

                    System.out.print("Enter Branch: ");
                    branch = sc.nextLine();

                    System.out.print("Enter CGPA: ");
                    cgpa = sc.nextDouble();
                    sc.nextLine();

                    Student s = new Student(usn, name, branch, cgpa);

                    students.add(s);
                    studentMap.put(usn, s);

                    System.out.println("Student registered successfully!");
                    break;

                case 2:
                    System.out.print("Enter USN to search: ");
                    usn = sc.nextLine();

                    if (studentMap.containsKey(usn)) {
                        System.out.println("\nStudent Found:");
                        studentMap.get(usn).display();
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter USN to remove: ");
                    usn = sc.nextLine();

                    if (studentMap.containsKey(usn)) {
                        Student temp = studentMap.remove(usn);
                        students.remove(temp);

                        System.out.println("Student record removed successfully!");
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 4:
                    if (students.isEmpty()) {
                        System.out.println("No students registered!");
                    } else {
                        System.out.println("\n===== REGISTERED STUDENTS =====");

                        Iterator<Student> itr = students.iterator();

                        while (itr.hasNext()) {
                            Student st = itr.next();
                            st.display();
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting Placement Registration System.");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}
