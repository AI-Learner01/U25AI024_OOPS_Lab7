import java.util.Scanner;

class Course {
    int id;
    String desc;
    int duration;
    double fees;

    Course(int id, String desc, int duration, double fees) {
        this.id = id;
        this.desc = desc;
        this.duration = duration;
        this.fees = fees;
    }

    void getData() {
        System.out.println(id + " " + desc + " " + duration + " " + fees);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Course[] c = new Course[5];

        for (int i = 0; i < 5; i++) 
        {
            System.out.println("Enter ID : ");
            int id = sc.nextInt();
            sc.nextLine();            
            System.out.println("Enter description : ");
            String desc = sc.nextLine();
            System.out.println("Enter duration : ");
            int dur = sc.nextInt();
            
            System.out.println("Enter fees : ");
            double fees = sc.nextDouble();
            c[i] = new Course(id, desc, dur, fees);
        }

        for (int i = 0; i < 5; i++) 
        {
            c[i].getData();
        }
    }
}