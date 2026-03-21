package gla.com.LibraryManagement;

public class Author extends Book
{
    String name;
    String bio;

    Author(String title, int publicationYear, String name, String bio)
    {
        super(title,publicationYear);
        this.name = name;
        this.bio = bio;
    }

    @Override
    public void displayInfo()
    {
        System.out.println("Tital of the book is : " + title);
        System.out.println("Publication year of the book is : " + publicationYear);
        System.out.println("Name of the author of the book is : " + name);
        System.out.println("Bio of author : " + bio);
    }
}
