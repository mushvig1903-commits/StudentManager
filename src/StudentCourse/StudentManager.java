package StudentCourse;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class StudentManager  {
    List<Student> students = new ArrayList<>();

    public void addStudent(Student student){
        students.add(student);
        System.out.println("Added to the list.");
    }


    public void listStudent(){
        if (students.isEmpty()){
            System.out.println("Student list is empty");
        }else {
        for (Student s : students){
            System.out.println("Studen List:");
            System.out.println(s);;
            System.out.println("______________");
          }
        }
    }
    public void updateStudent(int id, Scanner scanner){
        for (Student s : students){
            if (s.getId() == id){
                System.out.println("Enter student name:");
                String name = scanner.nextLine();
                s.setName(name);
            }
        }
    }
    public void deleteStudent(int id){
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()){
            Student s = iterator.next();
            if (s.getId() == id){
                iterator.remove();
                System.out.println("Student delete!");
            }
        }
    }
}
