import java.util.Scanner;
class Teacher {
    int id;
    String name;

    Teacher(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println(id + " " + name);
    }
}

class Student extends Teacher {
    int marks;   

    public Student(int id, String name, int marks) {
        super(id, name);
        this.marks = marks;
    }

    void show() 
    {
        display();
        System.out.println("Marks: " + marks);
    }

    public static void main(String[] args) 
    {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter roll_no : ");
        int roll_no=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Name : ");
        String name=sc.nextLine();
        System.out.println("Enter marks : ");
        int marks=sc.nextInt();
        Student s = new Student(roll_no,name,marks);
        s.show();
    }
}