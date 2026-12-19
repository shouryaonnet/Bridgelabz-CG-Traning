import java.util.Scanner;
public class HotelRate {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter Room Type (S/D/U): ");
        char room=sc.next().charAt(0);

        System.out.print("Enter Number of Nights: ");
        int nights=sc.nextInt();

        System.out.print("Peak Season (Yes/No): ");
        String peak=sc.next();

        System.out.print("Weekend (Yes/No): ");
        String weekend=sc.next();

        System.out.print("Breakfast (Yes/No): ");
        String breakfast=sc.next();
        double rate=0;
        switch(room) {
            case 'S':
                rate=2500;
                break;
            case 'D':
                rate=4000;
                break;
            case 'U':
                rate=7000;
                break;
            default:
                System.out.println("Invalid Room Type");
                return;
        }

        if(peak.equals("Yes")) {
            rate*=1.25;
        }
        if(weekend.equals("Yes")) {
            rate+=500;
        }
        if(breakfast.equals("Yes")) {
            rate+=350;
        }
        double total=rate*nights;
        System.out.printf("Nightly Rate : Rs %.2f%n",rate);
        System.out.printf("%d-Night Total: Rs %.2f%n",nights,total);

        sc.close();
    }
}