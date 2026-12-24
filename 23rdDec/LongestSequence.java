
import java.util.*;

public class LongestSequence {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int []arr=new int[n];

        HashSet<Integer> set=new HashSet<>();

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            set.add(arr[i]);
        }

        int maxLength=0;

        for(int num:set){
            if(!set.contains(num-1)){
                int count=1;
                int curr=num;

                while(set.contains(curr+1)){
                    count++;
                    curr++;
                }

                maxLength=Math.max(maxLength,count);
            }
        }

        System.out.println("Longest Consecutive Run Length: "+maxLength);
    }
}
