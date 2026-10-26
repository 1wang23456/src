package scanner;

import java.util.Scanner;

public class k2 {
    public static void main(String[] args) {
        int sum=0;
        int m=0;
        Scanner sc=new Scanner(System.in);
        while (sc.hasNextInt())
        {
            int a = sc.nextInt();
            sum = sum + a;
            m++;
            System.out.println("你输入了第"+m+"个数据"+"综合为"+sum);
        }

        System.out.println("和"+sum);
        System.out.println("平均"+(sum/m));
        sc.close();







    }






}
