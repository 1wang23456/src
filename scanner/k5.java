package scanner;

public class k5 {
    public static void main(String[] args) {
        for (int j = 1; j <= 9; j++) {

            for (int i = 1; i <= j; i++) {
                System.out.print(i + "*"+j+"="+(i*j));
                System.out.print("\t");
            }
            System.out.println();
        }

    }
}
