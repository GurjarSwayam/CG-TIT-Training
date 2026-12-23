import java.util.Scanner;

public class WarehouseShelfWalk {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // create a 2d array
        int a = sc.nextInt();
        int b = sc.nextInt();
        int[][] warehouse = new int[a][b];
        for (int i = 0; i < warehouse.length; i++) {
            for (int j = 0; j < warehouse[i].length; j++) {
                warehouse[i][j] = (int) (sc.nextInt());
            }
        }

        int left = 0;
        int right = warehouse[0].length - 1;
        int top = 0;
        int bottom = warehouse.length - 1;

        while (left <= right && top <= bottom) {

            // Top row: Left to Right
            for (int i = left; i <= right; i++) {
                System.out.print(warehouse[top][i] + " ");
            }
            top++;

            // Right column: Top to Bottom
            for (int i = top; i <= bottom; i++) {
                System.out.print(warehouse[i][right] + " ");
            }
            right--;

            // Bottom row: Right to Left
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    System.out.print(warehouse[bottom][i] + " ");
                }
                bottom--;
            }

            // Left column: Bottom to Top
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    System.out.print(warehouse[i][left] + " ");
                }
                left++;
            }
        }

    }
}
