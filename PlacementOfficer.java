import java.util.ArrayList;
import java.util.Scanner;

public class PlacementOfficer {
    public void addCompany(ArrayList<Company> companies , Scanner sc){
        System.out.println("Enter Company ID : ");
        int companyId=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Company Name : ");
        String companyName=sc.nextLine();
        System.out.println("Enter the Role of the employee : ");
        String role=sc.nextLine();
        System.out.println(" Average Package in LPA : ");
        int packageLPA=sc.nextInt();
        sc.nextLine();
        System.out.println(" Skills required are : ");
        String requiredSkill =sc.nextLine();
        System.out.println("Minimum CGPA required is : ");
        double minCGPA=sc.nextDouble();
        System.out.println("Backlogs allowed : ");
        int backlogs = sc.nextInt();
        companies.add(new Company(companyId,companyName,role,packageLPA,requiredSkill,minCGPA,backlogs));
        System.out.println("Company added successfully...");
        System.out.println("-------------------------------");

    }
    public void viewCompanies(ArrayList<Company> companies){
        if(companies.isEmpty()){
            System.out.println("No Companies are available...");
        }
        else{
            for(Company c : companies){
                c.viewCompany();
                System.out.println("-------------------------------");
            }
        }
    }
    public void viewApplications(ArrayList<Application> applications){
        if(applications.isEmpty()){
            System.out.println("No applications found");
        }
        else{
            for(Application a : applications){
                a.viewApplication();
                System.out.println("-------------------------------");
            }
        }
    }
}