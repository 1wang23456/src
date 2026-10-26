package scanner;

public class k4 {
    public static void main(String[] args) {
        int sum = 0;
        int sum2 = 0;

        for (int i = 0; i < 100; i += 2) {
            sum = sum + i;
        }
        System.out.println("偶数和" + sum);
        for (int j = 1; j < 100; j += 2) {
            sum2 = sum2 + j;
        }
        System.out.println("记数和" + sum2);
    }
}
