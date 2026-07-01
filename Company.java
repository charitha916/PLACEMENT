public class Company {
    int companyId;
    String companyName;
    String role;
    int packageLPA;
    String requiredSkill;
    double minCGPA;
    int maxbacklogs;

    public Company(int companyId,String companyName,String role,int packageLPA,String requiredSkill,double minCGPA,int maxbacklogs) {
        this.companyId=companyId;
        this.companyName = companyName;
        this.role=role;
        this.packageLPA=packageLPA;
        this.requiredSkill=requiredSkill;
        this.minCGPA = minCGPA;
        this.maxbacklogs=maxbacklogs;
    }

    public void viewCompany() {
        System.out.println("Company ID : "+this.companyId);
        System.out.println("Company : " + this.companyName);
        System.out.println("Role : "+this.role);
        System.out.println("Package : "+this.packageLPA);
        System.out.println("Required skills : "+this.requiredSkill);
        System.out.println("Minimum CGPA : " + this.minCGPA);
        System.out.println("Maximum Backlogs allowed : "+this.maxbacklogs);
    }
}