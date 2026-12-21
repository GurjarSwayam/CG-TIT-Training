import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char room = sc.next().charAt(0);
        int nights = sc.nextInt();

        boolean peakSeason = sc.nextBoolean();
        boolean weekend = sc.nextBoolean();
        boolean breakfast = sc.nextBoolean();

        double baseRate = 0;

        // Room type selection
        if (room == 'S') {
            baseRate = 2500;
        }
        else if (room == 'D') {
            baseRate = 4000;
        }
        else if (room == 'U') {
            baseRate = 7000;
        }
        else {
            System.out.println("Invalid Room Type");
            return;
        }

        // Peak season charge
        if (peakSeason) {
            baseRate += baseRate * 0.25;
        }

        // Additional per-night charges
        if (weekend) {
            baseRate += 500;
        }

        if (breakfast) {
            baseRate += 350;
        }

        double totalBill = baseRate * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", baseRate);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, totalBill);
    }
}

