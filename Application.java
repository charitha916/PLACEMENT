public class Application {
    int studentId;
    String studentName;
    int companyId;
    String companyName;
    String status;
    public Application(int studentId,String studentName,int companyId,String companyName,String status){
        this.studentId=studentId;
        this.studentName=studentName;
        this.companyId=companyId;
        this.companyName=companyName;
        this.status=status; 
    }
    public void viewApplication(){
        System.out.println("Student id : "+this.studentId);
        System.out.println("Student Name : "+this.studentName);
        System.out.println("Company id : "+this.companyId);
        System.out.println("Company Name : "+this.companyName);
        System.out.println("Status : "+this.status);
    }
}