import java.util.Scanner;

public class ExactChangeCoin {

    static int arr[] = {500, 100, 50, 25, 10, 5, 1};
    static int count[] = new int[arr.length];

    public static void main(String[] args) {

        ExactChangeCoin exactChange = new ExactChangeCoin();
        exactChange.change();

        for (int i = 0; i < arr.length; i++) {
            if (count[i] != 0) {
                System.out.println(arr[i] + " X " + count[i]);
            }
        }
    }

    public void change() {

        Scanner sc = new Scanner(System.in);

        int amount = sc.nextInt();
        int paid = sc.nextInt();

        int change = paid - amount;

        if (change < 0) {
            System.out.println("Insufficient payment");
            return;
        }

        for (int i = 0; i < arr.length; i++) {

            count[i] = change / arr[i];
            change = change % arr[i];

        }
    }
}
