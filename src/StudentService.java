import java.util.ArrayList;
import java.util.List;

public class StudentService {

    private List<Student> students = new ArrayList<>();

    public void addStudent(Student student){
            boolean exists = students.stream()
                            .anyMatch(s-> s.getId() == student.getId());
            if( exists){
                System.out.println("Duplicate Id is not allowed");
            }else {
                students.add(student);
                System.out.println("student add succesfully");
            }

    }
    public void displayStudent(){
        if (students.isEmpty()){
            System.out.println("No student");
            return ;
        }
        for (Student s: students){
            System.out.println("Id: "+ s.getId() +" name: " + s.getName() + " age: " +s.getAge());
        }
    }

    public void deleteStudent(int id){
        boolean removed = students.removeIf(s -> s.getId()== id);
        if( removed){
            System.out.println("student remove");
        }else{
            System.out.println("student not remove");
        }
    }

    public void updateStudentAge(int id, int age){
        for (Student s : students){
            if(s.getId()== id){
                s.setAge(age);
                System.out.println("Student update");
                return;
            }
        }
        System.out.println("student not fount");
    }
    public  void updateStudentName(int id , String Name){
        for (Student s :  students){
            if(s.getId()== id){
                s.setName(Name);
                System.out.println("Student update ");
                return;
            }
            System.out.println("Wrong name");
        }
    }
    public void searchStudent (String name){
        for (Student s : students){
            if(s.getName().equals(name)){
                System.out.println("we got student" +
                        "ID: "+ s.getId() +
                        "Name: " +s.getName() +
                        "age: " +s.getAge());
                return ;
            }
            System.out.println("Wrong name");
        }
    }
}
