
import java.util.Scanner;

public class UniversityScore {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter Marks of Subject 1: ");
        int m1=sc.nextInt();

        System.out.print("Enter Marks of Subject 2: ");
        int m2=sc.nextInt();

        System.out.print("Enter Marks of Subject 3: ");
        int m3=sc.nextInt();

        double percentage=(m1+m2+m3)/3.0;
        double score=percentage/10.0;

        String standing;

        if(m1<40 || m2<40 || m3<40 || score<4.0) {
            standing="Fail";
        } else if(score>=8.5 && m1>=50 && m2>=50 && m3>=50) {
            standing="First Division with Distinction";
        } else if(score>=6.0) {
            standing="First Division";
        } else {
            standing="Pass";
        }

        System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: %s%n",percentage,score,standing);

        sc.close();
    }
}
