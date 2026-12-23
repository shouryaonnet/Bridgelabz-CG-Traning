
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

/*14. Train Arrival 24-Hour Time Addition With Day Wrap
Scenario
Station announcer Meera adds a train's travel duration (in minutes) onto its departure time (24-hour HH and MM) to announce the exact arrival clock time and note how many days later it arrives.
Starting at 22:45 with a 195-minute journey, compute exact arrival day offset and HH:MM.
1. Convert to Total Minutes: (hour * 60 + minute) + duration.
2. Wrap Days: Days ahead = total / 1440; remaining minutes split back into HH and MM.
Problem Requirement
Add travel minutes onto a 24-hour departure time and compute arrival time and day rollover.
Sample Input


Departure: 22:45 | Travel Duration: 195 minutes
Sample Output


Arrival Time: 02:00 (+1 day) */