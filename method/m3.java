package method;

public class m3 {
    public static void main(String[] args) {
        double max = max(10, 20);
        System.out.println(max);
    }
    public static double max(double a, double b) {
        double max=0;
        if(a>b){
            max=a;
        }
        else if (b>a)  {
            max=b;
        }
        else{
            System.out.println("==");
        }
        return max;
    }
    public static int max(int a, int b) {
        int max=0;
        if(a>b){
            max=a;
        }
        else if (b>a)  {
            max=b;
        }
        else{
            System.out.println("==");
        }
        return max;
    }

}
