package ie.atu.week4;

public class Student {
    private String name;
    private String email;
    private String studentId;

    //default constructor
    public Student() {
        System.out.println();
        this.name = "";
        this.email = "";
        this.studentId = "";
    }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = this.email; }

    public String getStudentId() { return studentId; }

    public void setStudentId(String studentId) { this.studentId = this.studentId; }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", studentId='" + studentId + '\'' +
                '}';
    }
}