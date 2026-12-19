
import java.util.Scanner;

public class q7 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Room Type (S/D/U): ");
        char room=sc.next().charAt(0);
        System.out.print("Enter Number of Nights: ");
        int nights=sc.nextInt();

        System.out.print("Is it Peak Season? (true/false): ");
        boolean peakSeason=sc.nextBoolean();

        System.out.print("Is it Weekend? (true/false): ");
        boolean weekend=sc.nextBoolean();

        System.out.print("Do you want Breakfast? (true/false): ");
        boolean breakfast=sc.nextBoolean();
        double baseRate=0;

        switch(room) {
            case 'S':
                baseRate=2500;
                break;
            case 'D':
                baseRate=4000;
                break;
            case 'U':
                baseRate=7000;
                break;
            default:
                System.out.println("Invalid Room Type");
                sc.close();
                return;
        }
        if(peakSeason) {
            baseRate=baseRate+(baseRate*0.25);
        }
        double nightlyRate=baseRate;
        if(weekend) {
            nightlyRate+=500;
        }
        if(breakfast) {
            nightlyRate+=350;
        }
        double total=nightlyRate*nights;
        System.out.printf("Nightly Rate : Rs %.2f%n", nightlyRate);
        System.out.printf("Total Bill: Rs %.2f%n", total);
        sc.close();
    }
}
