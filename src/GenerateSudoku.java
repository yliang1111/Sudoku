import java.util.*;

public class GenerateSudoku {
    public static int difficulty = 3;

    public int[] Random(int arry[]){
        int[] rand = new int[arry.length];
        int end = arry.length;
        Random rad = new Random();
        for(int i = 0; i < arry.length; i++){
            int index = rad.nextInt(end);
            rand[i] = arry[index];
            arry[index] = arry[end - 1];
            end--;
        }
        return rand;
    }

    public int[] Random2(){
        int arry[] = new int[9];
        int arry1[] = Random(new int[]{1,4,7});
        int arry2[] = Random(new int[]{3,6,9});
        int arry3[] = Random(new int[]{2,5,8});

        Random rad = new Random();
        if(rad.nextInt(2)==1){
            for(int i = 0; i < 3;i++){
                arry[i] = arry1[i];
                arry[3+i] = arry2[i];
                arry[6+i] = arry3[i];
            }
        }else {
            for(int i = 0; i < 3;i++){
                arry[i] = arry1[i];
                arry[3+i] = arry3[i];
                arry[6+i] = arry2[i];
            }
        }
        return arry;
    }

    public int[][] board(){
        int[][] arry = new int[9][9];
        int[] rand1 = Random(new int[]{1,2,3,4,5,6,7,8,9});
        int[] rand2 = Random2();
        for(int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++){
                int k = (j+rand2[i])%9;
                arry[i][k] = rand1[j];
            }
        }
        int[] swap1 =  Random(new int[]{0,1,2});
        int[] swap2 =  Random(new int[]{3,4,5});
        int[] swap3 =  Random(new int[]{6,7,8});
        int[] swap = new int[9];

        for(int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                swap[j] = swap1[j];
                swap[j + 3] = swap2[j];
                swap[j + 6] = swap3[j];
            }
        }

        int[][] arry2 = new int[9][9];
        for(int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++){
                arry2[i][j] = arry[j][i];
            }
        }
        int[][] tmp = new int[9][9];
        for(int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++){
                tmp[i][j] = arry2[swap[i]][j];
            }
        }
        return tmp;
    }

    public void Randomblank(int arry[]){
        int[] index = Random(new int[]{0,1,2,3,4,5,6,7,8});
        Random rad = new Random();
        int blank = rad.nextInt(difficulty)+2;
        for(int i = 0; i < blank; i++){
            arry[index[i]] = 0;
        }
    }

    public GenerateSudoku(int difficulty) {
        GenerateSudoku.difficulty = difficulty;
    }
}
