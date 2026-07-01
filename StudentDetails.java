import java.util.ArrayList;
import java.util.Scanner;

public class StudentDetails {
    public void addStudent(ArrayList<Student> students,Scanner sc){
        System.out.println("Enter the student id : ");
        int id=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the Name of the Student : ");
        String name=sc.nextLine();
        System.out.println("Enter the email : ");
        String email=sc.nextLine();
        System.out.println("Enter the Phone number : ");
        long phoneno=sc.nextLong();
        System.out.println(" Enter your current CGPA : ");
        double cgpa=sc.nextDouble();
        sc.nextLine();
        System.out.println(" Enter the skills of student : ");
        String skills=sc.nextLine();
        System.out.println("enter the passed out year : ");
        int passedoutYear=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the backlogs of student : ");
        int backlogs=sc.nextInt();
        sc.nextLine();
        students.add(new Student(id,name,email,phoneno,cgpa,skills,passedoutYear,backlogs));
        System.out.println(" Students are added successfully...");
        System.out.println("---------------------------------------");
         }
         public void viewStudents(ArrayList<Student> students){
            if(students.isEmpty()){
             System.out.println("No students are available");
            }
            else{
            for(Student s : students){
                s.viewStudents();
                System.out.println("-------------------------------");
            }
        }
        }
          public void checkEligibility(ArrayList<Student> students,ArrayList<Company> companies,Scanner sc){
           System.out.println("enter the student id : ");
           int sid=sc.nextInt();
           sc.nextLine();
           System.out.println("enter the company id : ");
           int cId=sc.nextInt();
           Student foundStudent=null;
           Company foundCompany=null;
           for (Student s : students) {
                 if (s.id == sid) {
                     foundStudent = s;
                     break;
                 }
                }
                for (Company c : companies) {
                    if (c.companyId == cId) {
                        foundCompany = c;
                        break;
                    }
                }
        if(foundStudent==null){
            System.out.println("student not found");
            return;
        }
        if(foundCompany==null){
            System.out.println("company not found");
            return;
        } 
        if(foundStudent.cgpa >= foundCompany.minCGPA && foundStudent.backlogs <= foundCompany.maxbacklogs){
             System.out.println("Eligible");
        }
        else{
            System.out.println("Not Eligible");
        }
    }
    public void applyDrive(ArrayList<Student> students,ArrayList<Company> companies,ArrayList<Application> applications, Scanner sc) {
    System.out.println("Enter Student ID : ");
    int studentId = sc.nextInt();
    System.out.println("Enter Company ID : ");
    int companyId = sc.nextInt();
    Student foundStudent = null;
    Company foundCompany = null;
    for (Student s : students) {
        if (s.id == studentId) {
            foundStudent = s;
            break;
        }
    }
    for (Company c : companies) {
        if (c.companyId == companyId) {
            foundCompany = c;
            break;
        }
    }
    if (foundStudent == null) {
        System.out.println("Student not found...");
        return;
    }
    if (foundCompany == null) {
        System.out.println("Company not found...");
        return;
    }
    if (foundStudent.cgpa >= foundCompany.minCGPA && foundStudent.backlogs <= foundCompany.maxbacklogs) {

        Application app = new Application(foundStudent.id,foundStudent.name,foundCompany.companyId,foundCompany.companyName,"Applied");
        applications.add(app);
        System.out.println("Application Submitted Successfully...");
        System.out.println("--------------------------------------");
    } 
    else {
        System.out.println("You are not eligible for this company.");
        System.out.println("---------------------------------------");
    }
}
}