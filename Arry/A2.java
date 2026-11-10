package Arry;

public class A2
{
    public static void main(String[] args) {
int[][] arry=new int[3][4];
arry[0][0]=1;
arry[0][1]=2;
arry[0][2]=3;
        arry = new int[][]{{1, 2}, {3, 4}, {5, 6}};
      //  System.out.println(arry[0][1]);
        System.out.println(arry.length);
        System.out.println(arry[0].length);
        for (int i = 0; i < arry.length; i++) {
            for (int j = 0; j < arry[i].length; j++) {
                System.out.print(arry[i][j] + " ");
            }
        }
    }
}
