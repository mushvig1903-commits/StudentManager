package StudentCourse;

public class Student implements Payment{
    private int id;
    private String name;
    private String surName;
    private Course course; /// Kursun tipi
    public Student(int id, String name, String surName, Course course) {
        this.id = id;
        this.name = name;
        this.surName = surName;
        this.course = course;
    }
    public int getId() {return id;}
    public String getName() {return name;}
    public String getSurName() {return surName;}
    public Course getCourse() {return course;}

    public void setName(String name) {
        this.name = name;
    }

    public void showStudentInfo(){
    System.out.println("Course name: " + course+ " ID: " + id + " Student name: " + name + " Student surname: " + surName );
}
    @Override
    public String toString() {
        return "ID: " + id + " | Ad: " + name + " | Soyad: " + surName + " | Kurs: " + course.getCourseName();
    }
    @Override
    public void makePayment(double amount) {
        System.out.println(name + " by " + amount + " AZN was paid.");
    }

}
