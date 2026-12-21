import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int x1 = sc.nextInt(), y1 = sc.nextInt();
        int x2 = sc.nextInt(), y2 = sc.nextInt();

        int x3 = sc.nextInt(), y3 = sc.nextInt();
        int x4 = sc.nextInt(), y4 = sc.nextInt();

        // Calculate overlapping width and height
        int width = Math.min(x2, x4) - Math.max(x1, x3);
        int height = Math.min(y2, y4) - Math.max(y1, y3);

        if (width > 0 && height > 0) {
            int area = width * height;

            System.out.println("Zones Overlap: Yes | Overlap Area: " + area + " sq.m.");
        }
        else {
            System.out.println("Zones Overlap: No | Overlap Area: 0 sq.m.");
        }
    }
}

