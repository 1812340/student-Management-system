import java.sql.SQLOutput;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentService service = new StudentService();

        while(true){
            System.out.println("Student management system");
            System.out.println("1: Add Student");
            System.out.println("2: display Student");
            System.out.println("3: delete Student");
            System.out.println("4: Update Student Age");
            System.out.println("5: Update student name");
            System.out.println("6: search student");
            System.out.println("7: Exit");

        int choice = scanner.nextInt();
            switch (choice){
                case 1 -> {
                    System.out.println("Enter ID");
                    int id = scanner.nextInt();

                    System.out.println("enter name");
                    String name= scanner.next();

                    System.out.println("enter age");
                    int age = scanner.nextInt();

                    Student student = new Student(id, name, age);
                    service.addStudent(student);
                }
                case 2 ->{
                    System.out.println("display all student");
                    service.displayStudent();
                }
                case 3->{
                    System.out.println("Enter Id to Delete");
                    int id = scanner.nextInt();
                    service.deleteStudent(id);
                }
                case 4->{
                    System.out.println("Enter Id: ");
                    int id = scanner.nextInt();
                    System.out.println("enter age");
                    int age = scanner.nextInt();
                    System.out.println("update student");
                    service.updateStudentAge(id,age);
                }
                case 5-> {
                    System.out.println("Enter Id: ");
                    int id = scanner.nextInt();
                    System.out.println("enter age");
                    String name = scanner.next();
                    System.out.println("update student");
                    service.updateStudentName(id,name);
                }
                case 6->{
                    System.out.println("Search student by name");
                    String name = scanner.next();
                    service.searchStudent(name);
                }
                case 7 ->{
                    System.out.println("Exit");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Wrong input");
            }
        }

    }}

