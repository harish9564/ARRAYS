class StudentDetail {
    String name;
    String regno;
    String depart;
    String email;
    long number;

    void showDetails() {
        System.out.println("Name:" + name);
        System.out.println("RegNo:" + regno);
        System.out.println("Department:" + depart);
        System.out.println("Email:" + email);
        System.out.println("Number:" + number);
    }
}

public class student {

    public static void main(String[] args) {

        StudentDetail student = new StudentDetail();
        student.name ="Salman";
        student.regno = "25MIT015";
        student.depart = "M.SC IT";
        student.email = "salmanshaa1825@gmail.com";
        student.number = 8344655555L;

        StudentDetail student2 = new StudentDetail();
        student2.name ="Aswin";
        student2.regno = "25MIT015";
        student2.depart = "M.SC IT";
        student2.email = "aswinj@gmail.com";
        student2.number = 1234567890L;

        student.showDetails();
        student2.showDetails();
    }

}