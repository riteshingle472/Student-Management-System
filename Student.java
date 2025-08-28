public class Student {
    private String studentName;
    private int studentIdNo;
    private String Course;
    private String SemYear;
    private StringBuilder ClgName ;
    private String phoneNo;
    private StringBuilder StudentGmail;
    
    public Student(String studentName, int studentIdNo, String course , String SemYear, StringBuilder ClgName , String phoneNo , StringBuilder StudentGmail){
        this.studentName = studentName;
        this.studentIdNo = studentIdNo;
        this.Course = course;
        this.SemYear = SemYear;
        this.ClgName = ClgName;
        this.phoneNo = phoneNo;
        this.StudentGmail = StudentGmail;
    }

    public String getStudentName(){
        return studentName;
    }
    public int getstudentIdNo(){
        return studentIdNo;
    }
    public StringBuilder getClgName(){
        return ClgName;
    }
    public String getSemYear(){
        return SemYear;
    }
    public StringBuilder getstudentGmail(){
        return StudentGmail;
    }
    public String getCourse(){
        return Course;
    }
    public String getPhoneNo(){
        return phoneNo;
    }
    
}