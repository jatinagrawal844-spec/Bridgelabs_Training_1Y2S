package gla.com.SchoolSystem;

public class Runner
{
    public static void main(String[] args) {
        Teacher t = new Teacher("Mukesh", 35, "Mathematics");
        Student s = new Student("Jatin", 20, "B.tech");
        Staff st = new Staff("Rampal", 40, "Administration");

        t.displayInfo();
        t.displayRole();

        System.out.println();

        s.displayInfo();
        s.displayRole();

        System.out.println();

        st.displayInfo();
        st.displayRole();
    }
}
