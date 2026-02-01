import java.util.Scanner;
public class MainProgram {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Student Roll No : ");
        int sRollNumber = sc.nextInt();
        System.out.print("Enter the Student Name : ");
        String sName = sc.nextLine();
        sc.nextLine();
        System.out.print("Enter the Enrolled course Name : ");
        String sCourseName = sc.nextLine();

        System.out.print("Enter sub1 Marks : ");
        int sub1Marks = sc.nextInt();

        System.out.print("Enter sub2 Marks : ");
        int sub2Marks = sc.nextInt();

        System.out.print("Enter sub3 Marks : ");
        int sub3Marks = sc.nextInt();

        System.out.print("Enter sub4 Marks : ");
        int sub4Marks = sc.nextInt();

        System.out.print("Enter sub5 Marks : ");
        int sub5Marks = sc.nextInt();

        Student student = new Student();
        student.rollNumber = sRollNumber;
        student.name = sName;
        student.courseName = sCourseName;

        student.storeMarks(sub1Marks, sub2Marks, sub3Marks, sub4Marks, sub5Marks);
		
		student.calculateTotalMarks();
		
		student.percentageCaculation();

    }
}
