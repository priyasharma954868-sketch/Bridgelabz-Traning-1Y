package Com.GLA.MainApp;

import Com.GLA.Library.Members.Members;
import Com.GLA.Library.transactions.Transaction;
import Com.GLA.college.Student.Student;
import Com.GLA.college.faculty.Faculty;

import java.awt.print.Book;

public class MainApp {
    public static void main(String[] args) {
        System.out.println("-------------------------------Creating and Using User Defined Packages-----------------------------------------------");
        Student s = new Student("Priya Sharma", 49);
        Faculty f = new Faculty("Tanmay", "Java");
        s.display();
        f.display();

        Book b = new Book("Java Programming");
        Members m = new Members("Jaya");
        Transaction t = new Transaction();

        b.addBook();
        m.registerMember();
        t.issueBook()
    }
}
