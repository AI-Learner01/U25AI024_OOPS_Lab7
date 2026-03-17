class ProjectBase {

    public void debug() 
    {
        System.out.println("Debugging information");
    }

    public void log(String message) 
    {
        System.out.println("Log: " + message);
    }
}

class Employee extends ProjectBase 
{

    void work() 
    {
        System.out.println("Employee class ");
    }
}

class Manager extends ProjectBase 
{

    void manage() 
    {
        System.out.println("Manager class ");
    }
}
public class inheritanceDemo 
{
    public static void main(String[] args) 
    {

        Employee e = new Employee();
        Manager m = new Manager();

        e.work();
        e.debug();     
        System.out.println();
        m.manage();
        m.debug();     
    }
}