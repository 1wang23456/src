package scanner;

public class k6
{
    public static void main(String[] args)
    {
        for (int i = 1; i<=5; i++) {

            for (int k = 5; k>=i ; k--) {
                System.out.print(" ");

            }
            for (int j = 1; j <= i; j++) {
                if (j ==1&i==1) {
                    System.out.print("元神");

                }
                    System.out.print("神");


                }
                for (int l = 1; l < i; l++) {
                    System.out.print("神");
                    }
                    System.out.println();
        }
    }
}
