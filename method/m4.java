package method;

public class m4 {
    public static void main(String[] args) {
        m4 m4 = new m4();
         m4.ok(1,2,3);
    }

    public static void ok(int...i) {
        System.out.println(i[2]);
    }
}
