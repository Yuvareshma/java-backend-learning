public class Student {
    String name;
    int id;
    double gpa;
    String department;
    Student(){
        System.out.println("Student class is called");
    }
    Student(String name,int id,double gpa,String department){
        this.name=name;
        this.id=id;
        this.department=department;
        this.gpa=gpa;
    }
    public void printStudentDetails(){
        System.out.println("Name: "+name+"\nId: "+id+"\nDepartment: "+department+"\nGpa: "+gpa);
    }
    public void setName(String name){
        this.name=name;
    }
    public String getName() {
        return name;
    }
    public void setID(int id){
        this.id=id;
    }
    public int getId() {
        return id;
    }
    public double getGpa() {
        return gpa;
    }
    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
}
