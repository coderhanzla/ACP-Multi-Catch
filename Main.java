import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            int x = Integer.parseInt(sc.nextLine());
            int y = Integer.parseInt(sc.nextLine());

            int z = x / y;
            System.out.println(z);

            int[] arr = new int[2];
            arr[0] = Integer.parseInt(sc.nextLine());
            arr[1] = Integer.parseInt(sc.nextLine());

            System.out.println(arr[2]);
        }
        catch (ArithmeticException e) {
            System.out.println(e);
        }
        catch (NumberFormatException e) {
            System.out.println(e);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(e);
        }
        catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}
