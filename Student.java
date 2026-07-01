public class Student {
    int id;
    String name;
    String email;
    long phoneno;
    double cgpa;
    String skills;
    int passedoutYear;
    int backlogs;

    public Student(int id, String name,String email,long phoneno, double cgpa,String skills,int passedoutYear,int backlogs) {
        this.id = id;
        this.name = name;
        this.email=email;
        this.phoneno=phoneno;
        this.cgpa = cgpa;
        this.skills=skills;
        this.passedoutYear=passedoutYear;
        this.backlogs=backlogs;
    }

    public void viewStudents() {
        System.out.println("ID : " + this.id);
        System.out.println("Name : " + this.name);
        System.out.println("Email : "+this.email);
        System.out.println("Phone Number : "+this.phoneno);
        System.out.println("CGPA : " +this.cgpa);
        System.out.println("Skills : "+this.skills);
        System.out.println("Paased out year : "+this.passedoutYear);
        System.out.println("Backlogs : "+this.backlogs);
    }
}