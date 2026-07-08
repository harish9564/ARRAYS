class student {
    public String Name;
    public String RegNo;
    public String Department;

    public void setName(String Name) {
        this.Name = Name;
    }
    public void setRegNo(String RegNo) {
        this.RegNo = RegNo;
    }
    public void setDepartment(String Department) {
        this.Department = Department;
    } 
    
    public String getName() {
        return Name;
    }
    public String getRegNo() {
        return RegNo;
    }
    public String getDepartment() {
        return Department;
    }        
}

public class encapsulation {
    public static void main(String[] args) {
        student s = new student();
        s.setName("Salman");
        s.setRegNo("25MIT015");
        s.setDepartment("M.SC IT");

        System.out.println("Student Name: " + s.getName());
        System.out.println("Student Registration No: " + s.getRegNo());
        System.out.println("Student Department: " + s.getDepartment());
    }

}