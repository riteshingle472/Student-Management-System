import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class StudentManager {

    ArrayList<Student> studentList = new ArrayList<>();
    Map<Integer, Student> stdMap = new HashMap<>();

    
    public void addList(Student student){
        studentList.add(student);
        stdMap.put(student.getstudentIdNo(), student);
    }

     public void showStudentInfo(){
        for(Student info : studentList){
            
            System.out.println("Student Name : "+info.getStudentName());
            System.out.println("Student Id : "+info.getstudentIdNo());
            System.out.println("Student Course : "+info.getCourse());
            System.out.println("Student Year : "+info.getSemYear());
            System.out.println("College Name : "+info.getClgName());
            System.out.println("Student PhoneNo. : "+info.getPhoneNo());
            System.out.println("Student Gmail : "+info.getstudentGmail());
            
            
        }
    }

    public ArrayList<Student> getStudentList(){
        return studentList;
    }

    public Student removeStudent(int id){
        Student Remove = stdMap.remove(id);
        studentList.remove(Remove);
        return Remove;
    }

    public Student getId(int id){
        return stdMap.get(id);
    }

}