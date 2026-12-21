import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        char zone = sc.next().charAt(0);
        double weight = sc.nextDouble();
        boolean hazardous = sc.nextBoolean();
        boolean priority = sc.nextBoolean();

        double rate = 0;

        switch (zone) {
            case 'N':
                rate = 12;
                break;
            case 'S':
                rate = 15;
                break;
            case 'E':
                rate = 18;
                break;
            case 'W':
                rate = 14;
                break;
            default:
                System.out.println("Invalid Zone");
                return;
        }

        double baseCharge = weight * rate;

        double heavyFee = 0;
        if (weight > 50) {
            heavyFee = baseCharge * 0.10;
        }

        double hazardFee = 0;
        if (hazardous) {
            hazardFee = 500;
        }

        double total = baseCharge + heavyFee + hazardFee;

        if (priority) {
            total *= 1.25;
        }

        System.out.printf("Zone Base Charge  : Rs %.2f%n", baseCharge);
        System.out.printf("Heavy Fee (10%%)   : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total    : Rs %.2f%n", total);
    }
}
