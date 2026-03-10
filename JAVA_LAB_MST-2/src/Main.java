import java.io.File;
import java.io.IOException;
import java.util.Scanner;

import com.student.model.Student;
import com.student.service.StudentService;
import com.student.util.InvalidMarksException;

public class Main {

    public static void main(String[] args){

        try{

            File file = new File("students.txt");

            if(file.createNewFile()){
                System.out.println("file is created");
            }else{
                System.out.println("file exists");
            }

            Scanner sc = new Scanner(System.in);

            System.out.println("Enter Student ID:");
            String id = sc.nextLine();

            System.out.println("Enter Name:");
            String name = sc.nextLine();

            System.out.println("Enter Marks:");
            int marks = sc.nextInt();

            Student s = new Student(id, name);
            s.AddMarks(marks);

            StudentService service = new StudentService();

            service.addStudent(s);
            service.displayStudents();

            sc.close();

        }
        catch(InvalidMarksException e){
            System.out.println(e.getMessage());
        }
        catch(IOException e){
            e.printStackTrace();
        }
    }
}