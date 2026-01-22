package StudentCourse;

public class OnlineCourse extends Course{
    public OnlineCourse(double price) {
        super("Online Course", price);
    }
    @Override
    protected void startCourse() {
        System.out.println("Student start course" + getCourseName());
    }
}
