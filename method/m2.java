package method;

public class m2 {
    public static void main(String[] args) {
        int x=10;
        change(x);
        System.out.println("外面的x" +x);

    }

    public static void change(int a) {
a=100;
        System.out.println("方法里的a:"+a);
    }
}
