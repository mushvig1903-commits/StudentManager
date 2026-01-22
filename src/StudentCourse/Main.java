package StudentCourse;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        StudentManager studentManager = new StudentManager();
        Scanner input = new Scanner(System.in);
        while (true){
            System.out.println("1. Add student\n" +
                    "2. List students\n" +
                    "3. Update student\n" +
                    "4. Delete student\n" +
                    "0. Exit");
            int choice = input.nextInt();
            input.nextLine();
            if (choice == 0){
                System.out.println("Exit system");
                break;
            }

            switch (choice){
                case 1:
                    System.out.println("Enter student id");
                    int id = input.nextInt();
                    input.nextLine();

                    System.out.println("Enter student name:");
                    String name = input.nextLine();

                    System.out.println("Enter student surname");
                    String surname = input.nextLine();

                    System.out.println("Enter course (Online/Offline): ");
                    String courseType = input.nextLine();

                    System.out.println("Enter course price");
                    double coursePrice = input.nextDouble();
                    input.nextLine();
                    Course course;
                    if (courseType.equalsIgnoreCase("online")){
                        course = new OnlineCourse(coursePrice);
                    }else {
                        course = new OfflineCourse(coursePrice);
                    }
                    Student newStudent = new Student(id, name, surname, course);

                    System.out.print("Enter the payment amount: ");
                    double paymentAmount = input.nextDouble();
                    input.nextLine();

                    //studentManager.makePayment(paymentAmount);
                    newStudent.makePayment(paymentAmount);
                    studentManager.addStudent(newStudent);
                    System.out.println("Student added successfully!");
                    break;
                case 2:
                    studentManager.listStudent();
                    break;
                case 3:
                    System.out.println("Type the ID of the student you want to update");
                    int newId = input.nextInt();
                    studentManager.updateStudent(newId, input);
                    break;
                case 4:
                    System.out.println("Type the ID of the student you want to delete:");
                    int deleteId = input.nextInt();
                    studentManager.deleteStudent(deleteId);
                    break;

            }
        }
    }
}
