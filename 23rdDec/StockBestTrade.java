
import java.util.*;

public class StockBestTrade {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int []arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        int minPrice=arr[0];
        int maxProfit=0;
        int buyPrice=0;
        int sellPrice=0;

        for(int i=1;i<n;i++){
            int profit=arr[i]-minPrice;

            if(profit>maxProfit){
                maxProfit=profit;
                buyPrice=minPrice;
                sellPrice=arr[i];
            }

            if(arr[i]<minPrice){
                minPrice=arr[i];
            }
        }

        System.out.println("Best Trade Profit: Rs "+maxProfit+
        " (Buy @ Rs "+buyPrice+", Sell @ Rs "+sellPrice+")");
    }
}
