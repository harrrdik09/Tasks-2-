import javax.xml.crypto.dsig.spec.XSLTTransformParameterSpec;
import java.util.ArrayList;
import java.util.Scanner;

public class Task2 {

    ArrayList<Student> students = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);

    // Method
    public void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Grade in A+,A,B,B+,C and F for Fail : ");
        String grade = scanner.nextLine();

        students.add(new Student(id, name, grade));
        System.out.println("Student added successfully");
    }

    // display students
    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println(" No students found.");
        } else {
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }

    public static void main(String[] args) {

        Task2 teacher = new Task2();
            boolean x=true;
            Scanner sc = new Scanner(System.in);
            boolean flag = true;
                while(flag)
                {
                    if (x == false)
                 {
                    flag = false;

                }else
                    {
                             teacher.addStudent();
                             System.out.println("You Want Add More type \"true\" otherwise \"false\" ");
                             x = sc.nextBoolean();
                     }
                }
        teacher.displayStudents();
    }

    // Inner Student class
    static class Student {
        int id;
        String name;
        String grade;

        public Student(int id, String name, String grade) {
            this.id = id;
            this.name = name;
            this.grade = grade;
        }

        @Override
        public String toString() {
            return "ID: " + id + ", Name: " + name + ", Grade: " + grade;
        }
    }
}
