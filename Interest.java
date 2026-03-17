import java.util.Scanner;
public class Interest 
{
    public static void main (String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Principal amount : ");
        double pr=sc.nextDouble();
        System.out.println("Enter rate of interest : ");
        double rate = sc.nextDouble();
        System.out.println("Enter months : ");
        double t=sc.nextDouble();

        System.out.println("Simple Interest : "+(pr*rate*t)/(12*100));
    }
}