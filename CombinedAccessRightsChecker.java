import java.util.Scanner;
public class CombinedAccessRightsChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int code = sc.nextInt();

        if ((code & 1) != 0)
            System.out.println("View: Yes");
        else
            System.out.println("View: No");

        if ((code & 2) != 0)
            System.out.println("Edit: Yes");
        else
            System.out.println("Edit: No");

        if ((code & 4) != 0)
            System.out.println("Delete: Yes");
        else
            System.out.println("Delete: No");
    }

}
