package scanner;

import java.util.Scanner;

public class k3 {
    public static void main(String[] args) {
        int a=0;
        float b=0.0f;
        Scanner sc=new Scanner(System.in);
        if (sc.hasNextInt())
        {
             a=sc.nextInt();
            System.out.println("输入为"+a);

        }
        else if (sc.hasNextFloat())
        {
          b=sc.nextFloat();
            System.out.println("小数为"+b);
        }
        else
        {
            System.out.println("输入无效");
        }
 sc.close();
    }
}
