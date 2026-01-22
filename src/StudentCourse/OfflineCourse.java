package StudentCourse;

public class OfflineCourse extends Course{
    public OfflineCourse(double price) {
        super("Offline course", price);
    }

    @Override
    protected void startCourse() {
        System.out.println("Student start offline course" + getCourseName());
    }
}
