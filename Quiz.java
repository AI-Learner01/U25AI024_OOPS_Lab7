import java.util.Scanner;    
enum Result { CORRECT, WRONG, UNANSWERED }

public class Quiz {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter responses :");
        String[] s1=new String[4];
        for (int i=0;i<4;i++)
            s1[i]=sc.nextLine();
        args = new String[]{s1[0],s1[1],s1[2],s1[3]};

        char[] correct = {'C', 'A', 'B', 'D'};
        int right = 0, wrong = 0;

        System.out.println("QUESTION SUBMITTED ANS CORRECT ANS RESULT");

        for (int i = 0; i < correct.length; i++) {

            char submitted = args[i].toUpperCase().charAt(0);
            Result result;

            if (submitted == 'X') {
                result = Result.UNANSWERED;
            } else if (submitted == correct[i]) {
                result = Result.CORRECT;
                right++;
            } else {
                result = Result.WRONG;
                wrong++;
            }

            System.out.println((i + 1) + "        " + submitted + "            "
                    + correct[i] + "        " + result);
        }

        System.out.println("\nNo. of correct answers: " + right);
        System.out.println("No. of wrong answers: " + wrong);

        if (right >= 2)
            System.out.println("The candidate passed.");
        else
            System.out.println("The candidate failed.");
    }
}