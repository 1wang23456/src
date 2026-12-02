package SF;

import java.util.Scanner;

public class s2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();//设定要输入n个随机数
        int[]  a=new int[1001];//设置盒子数,即为随机数生成范围;
        for (int i = 0; i <n; i++) {//输入设定的n个随机数,检测输入的数,通过对应盒子a[?]来加1实现把数计算次数顺便记录输入那些数
            int x=sc.nextInt();
            a[x]++;
        }
        for (int i = 0; i < 1000; i++) {//重点:通for一个个盒子检测实现随机输入从1到1000的排序
                  if(a[i]!=0){
            System.out.print(i+" ");}
            }
        }
    }


