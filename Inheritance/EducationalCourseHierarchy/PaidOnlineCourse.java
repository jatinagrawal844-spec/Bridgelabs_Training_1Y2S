package gla.com.EducationalCourseHierarchy;

public class PaidOnlineCourse extends OnlineCourse
{
        int fees;
        int discount;
        PaidOnlineCourse(String courseName, int duration, String platform, String isRecorded, int fees, int discount)
        {
            super(courseName,duration,platform,isRecorded);
            this.fees = fees;
            this.discount = discount;
        }

    @Override
    public void displayInfo() {
        System.out.println("Name of course: " + courseName);
        System.out.println("Duration of course: " + duration);
        System.out.println("Platform of course: " + platform);
        System.out.println("Recorded or not: " + isRecorded);
        System.out.println("Fees of course: " + fees);
        System.out.println("Discount: " + discount);
    }
}
