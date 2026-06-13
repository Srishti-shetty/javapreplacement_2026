import java.util.Scanner;
class Student {
    String name;
    String usn;
    double cgpa;
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();
        Student[] s = new Student[n];
        for(int i = 0; i < n; i++) {
            s[i] = new Student();
            System.out.println("Enter Student " + (i + 1) + " Details");
            System.out.print("Name: ");
            s[i].name = sc.nextLine();
            System.out.print("USN: ");
            s[i].usn = sc.nextLine();
            System.out.print("CGPA: ");
            s[i].cgpa = sc.nextDouble();
            sc.nextLine();
        }
        System.out.println("\nStudent Details");
        for(int i = 0; i < n; i++) {
            System.out.println("Name: " + s[i].name);
            System.out.println("USN: " + s[i].usn);
            System.out.println("CGPA: " + s[i].cgpa);
            System.out.println();
        }
    }
}