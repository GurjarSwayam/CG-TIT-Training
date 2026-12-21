import java.time.LocalDate;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(); // Year
        int b = sc.nextInt();    // Month  
        int c = sc.nextInt();   // Day
        LocalDate date = LocalDate.of(a, b, c);

        LocalDate nextDate = date.plusDays(1);

        System.out.println(nextDate);
    }
}
