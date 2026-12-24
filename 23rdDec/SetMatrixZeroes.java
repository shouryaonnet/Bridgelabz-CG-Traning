
import java.util.*;

public class SetMatrixZeroes {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);

        int row=sc.nextInt();
        int col=sc.nextInt();

        int [][]arr=new int[row][col];

        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                arr[i][j]=sc.nextInt();
            }
        }

        boolean []zeroRow=new boolean[row];
        boolean []zeroCol=new boolean[col];

        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(arr[i][j]==0){
                    zeroRow[i]=true;
                    zeroCol[j]=true;
                }
            }
        }

        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(zeroRow[i] || zeroCol[j]){
                    arr[i][j]=0;
                }
            }
        }

        for(int i=0;i<row;i++){
            System.out.println(Arrays.toString(arr[i]));
        }
    }
}
