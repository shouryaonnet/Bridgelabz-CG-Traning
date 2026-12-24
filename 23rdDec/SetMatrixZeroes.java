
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
/*6. Grid Row-Zero Cleaner (Without Chain Reaction)
Scenario
At GridLogic, a 3-by-3 status sheet ([[1,1,1],[1,0,1],[1,1,1]]) flags failed sectors using 0. Whenever a 0 appears, its entire row and entire column must turn to 0—careful not to turn the whole sheet into zeros accidentally while sweeping!
First record which rows and columns hold an original 0, then apply the zeroing cleanly in a second pass.
1. Two-Pass Rule: Record zero rows and zero columns separately before overwriting.
2. Print: Display all 3 updated rows.
Problem Requirement
Zero out every row and column containing an original 0 inside a 3-by-3 grid without cascading.
Sample Input


Grid: [[1, 1, 1], [1, 0, 1], [1, 1, 1]]
Sample Output


[1, 0, 1]
[0, 0, 0]
[1, 0, 1] */