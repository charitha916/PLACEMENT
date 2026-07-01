import java.util.*;
public class Main {
    public static void main(String[] args){
     Scanner sc=new Scanner(System.in);
    ArrayList<Student> students = new ArrayList<>();
    ArrayList<Company> companies = new ArrayList<>();
    ArrayList<Application> application = new ArrayList<>();
    StudentDetails studentDetails=new StudentDetails();
    PlacementOfficer placementOfficer=new PlacementOfficer();
    while(true){
        System.out.println("WELCOME TO CAMPUS PLACEMENTS MANAGEMENT SYSTEM");
        System.out.println("1 ==> Placement Officer");
        System.out.println("2 ==> Student");
        System.out.println("3 ==> Exit");
        System.out.println("Enter Your Choice");
        int choice = sc.nextInt();
        switch(choice){
            case 1:
                int officerChoice;
                do{
                    System.out.println("1 ==> Add Company");
                    System.out.println("2 ==> View Company");
                    System.out.println("3 ==> View Applications");
                    System.out.println("4 ==> Back");
                    System.out.print("Enter your choice : ");
                    officerChoice=sc.nextInt();
                    switch(officerChoice){
                        case 1:
                            placementOfficer.addCompany(companies, sc);
                            break;
                        case 2:
                            placementOfficer.viewCompanies(companies);
                            break;
                        case 3:
                            placementOfficer.viewApplications(application);
                            break;
                        case 4:
                            System.out.println(" you are back to Main menu...");
                            break;
                        default :
                        System.out.println("Invalid Choice");
                    }
                }
                    while(officerChoice!=4);
                    break;
            case 2:
                int studentChoice;
                do{
                    System.out.println("1==> Student Register");
                    System.out.println("2==> View Students");
                    System.out.println("3==> Check Eligibility");
                    System.out.println("4==> Apply For Drives");
                    System.out.println("5==> Back");
                     System.out.print("Enter your choice : ");
                    studentChoice=sc.nextInt();
                    switch(studentChoice){
                        case 1:
                            studentDetails.addStudent(students, sc);
                            break;
                        case 2:
                            studentDetails.viewStudents(students);
                            break;
                        case 3:
                            studentDetails.checkEligibility(students, companies, sc);
                            break;
                        case 4:
                            studentDetails.applyDrive(students,companies,application,sc);
                            break;
                        case 5:
                            System.out.println("returning to main menu...");
                            break;
                        default:
                            System.out.println("Invalid choice");
                    }
                }
                while(studentChoice!=5);
                    break;
            case 3:
                System.out.println("Thank You....");
                System.exit(0);           
             }
                }
            }
        }