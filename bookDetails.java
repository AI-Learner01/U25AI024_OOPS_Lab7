import java.util.Scanner;
class book
{
    int bookId;
    String title;
    String author;
    double price;
    book(int bookId, String title, String author, double price)
    {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
    }

}
class periodical extends book
{
    String period;
    periodical(int bookId, String title, String author, double price, String period)
    {
        super(bookId, title, author, price);
        this.period = period;
    }

    void modifyPrice(double newPrice)
    {
        this.price = newPrice;
    }

    void modifyPeriod(String newPeriod)
    {
        this.period = newPeriod;
    }

}

public class bookDetails
{
    public static void main(String[] args) 
    {

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Book ID :");
        int book_id=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Title :");
        String title=sc.nextLine();
        System.out.println("Enter Author :");
        String author=sc.nextLine();
        System.out.println("Enter Price :");
        double price=sc.nextDouble();
        sc.nextLine();
        System.out.println("Enter Period :");
        String period=sc.nextLine();
        periodical periodical1 = new periodical(book_id,title,author,price,period);
        
        System.out.println("Book ID: " + periodical1.bookId);
        System.out.println("Title: " + periodical1.title);
        System.out.println("Author: " + periodical1.author);
        System.out.println("Price: Rs." + periodical1.price);
        System.out.println("Period: " + periodical1.period);

        System.out.println("Enter updated price : ");
        double upr=sc.nextDouble();
        periodical1.modifyPrice(upr);
        sc.nextLine();
        System.out.println("Modify Period : ");
        String upd=sc.nextLine();
        periodical1.modifyPeriod(upd);
        
        System.out.println("\nUpdated Price: Rs." + periodical1.price);
        System.out.println("Updated Period: " + periodical1.period);
        
    }
}