package gla.com.EducationalCourseHierarchy;

public class OnlineCourse extends Course
{
    String platform;
    String isRecorded;
    OnlineCourse(String courseName, int duration, String platform, String isRecorded)
    {
        super(courseName,duration);
        this.platform = platform;
        this.isRecorded = isRecorded;
    }
    public void displayInfo()
    {
        System.out.println("Ram Ram");
    }
}
