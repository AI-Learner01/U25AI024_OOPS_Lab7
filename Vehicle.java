import java.util.Scanner;

class vehicl
{
    String company;
    String model;
    int year;
    vehicl(String company, String model , int year)
    {
        this.company = company;
        this.model = model;
        this.year = year;
    }
}

class car extends vehicl
{
    int maxSpeed;
    car(String company, String model , int year, int maxSpeed)
    {
        super(company, model, year);
        this.maxSpeed = maxSpeed;
    }
    void maxSpeed(){
        System.out.println("Max Speed of Car: " + maxSpeed + " km/h");
    }
    void show()
    {
        System.out.println("company: "+company);
        System.out.println("Model: "+model);
        System.out.println( "year: "+ year);
    }
}

class bicycle extends vehicl
{
    int maxSpeed;
    bicycle(String company, String model , int year, int maxSpeed)
    {
        super(company, model, year);
        this.maxSpeed = maxSpeed;
    }
    void maxSpeed()
    {
        System.out.println("Max Speed of bicycle: " + maxSpeed + " km/h");
    }
    void show()
    {
        System.out.println("company: "+company);
        System.out.println("Model: "+model);
        System.out.println( "year: "+ year);
    }
}

class scooter extends vehicl
{
    int maxSpeed;
    scooter(String company, String model , int year, int maxSpeed)
    {
        super(company, model, year);
        this.maxSpeed = maxSpeed;
    }
    void maxSpeed()
    {
        System.out.println("Max Speed of scooter: " + maxSpeed + " km/h");
    }
    void show()
    {
        System.out.println("company: "+company);
        System.out.println("Model: "+model);
        System.out.println( "year: "+ year);
    }
}

public class Vehicle
{
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);
        System.out.print("enter the maximum speed of HONDA CAR: ");
        int cspeed = input.nextInt();
        car car1= new car("Honda", "civic", 2024, cspeed);
        System.out.print("enter the maximum speed of HERO Bicycle: ");
        int bspeed = input.nextInt();
        bicycle bicycle1= new bicycle("HERO", "offtrack", 2024, bspeed);
        System.out.print("enter the maximum speed of SUZUKI SCOOTER: ");
        int sspeed = input.nextInt();
        scooter scooter1= new scooter("SUZUKI", "Access125", 2022, sspeed);
        car1.show();
        car1.maxSpeed();
        System.out.println("----------------------------------------------------------");
        bicycle1.show();
        bicycle1.maxSpeed();
        System.out.println("----------------------------------------------------------");
        scooter1.show();
        scooter1.maxSpeed();
        input.close();
    }
}