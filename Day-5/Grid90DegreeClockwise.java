// package Day-5;

public class Grid90DegreeClockwise {
    public static void main(String[] args){
        int[][] grid = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int n = grid.length;
        int[][] ans = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                ans[j][n - i - 1] = grid[i][j];
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(ans[i][j] + " ");
            }
            System.out.println();
        }
    }
}
