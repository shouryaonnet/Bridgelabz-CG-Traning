
import java.util.Scanner;

public class TrainArrival {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter Departure Hour: ");
        int hour=sc.nextInt();

        System.out.print("Enter Departure Minute: ");
        int minute=sc.nextInt();

        System.out.print("Enter Travel Duration in Minutes: ");
        int duration=sc.nextInt();

        if(hour<0 || hour>23 || minute<0 || minute>59 || duration<0) {
            System.out.println("Invalid Input");
            sc.close();
            return;
        }
        int total=(hour*60)+minute+duration;
        int days=total/1440;
        int remaining=total%1440;
        int arrivalHour=remaining/60;
        int arrivalMinute=remaining%60;

        System.out.printf("Arrival Time: %02d:%02d (+%d day)%n",arrivalHour,arrivalMinute,days);

        sc.close();
    }
}
