package method;

import java.util.Scanner;

public class m5 {
    public static void main(String[] args) {
 boolean ne=true;
Scanner sc=new Scanner(System.in);
while(ne) {
    System.out.println("第一个数");
    double n1 = sc.nextDouble();
    System.out.println("符号");
    String n2 = sc.next();
    System.out.println("第2个数");
    double n3 = sc.nextDouble();
    double result = calculate(n1,n2,n3);
    System.out.println(result);
    System.out.println("继续"+"yes/no");
    String n4 = sc.next();
    if(n4.equals("no")){
        break;
    }
}
      sc.close();
}
    public static double  calculate (double num1,String num2, double num3) {
if (num2.equals("+")){
    return num1+num3;
    }
if (num2.equals("-")){
return num1-num3;}
if (num2.equals("*")){
    return num1*num3;
}
if (num2.equals("/")) {
    if (num3 == 0) {
        System.out.println("404");
        return -1;
    }
    return num1 / num3;
                      }
    else{
        System.out.println("魔了");
        return 0;
    }

    }
}
