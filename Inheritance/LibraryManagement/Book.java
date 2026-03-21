package gla.com.LibraryManagement;

public class Book {
    String title;
    int publicationYear;

    Book(String title, int publicationYear)
    {
        this.title = title;
        this.publicationYear = publicationYear;
    }
    public void displayInfo()
    {
        System.out.println("Display the info of book");
    }
}
