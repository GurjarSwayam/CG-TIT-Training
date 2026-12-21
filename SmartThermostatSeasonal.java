import java.util.Scanner;
public class SmartThermostatSeasonal {

    public static void main(String[] args) {
        // Example usage of the SmartThermostatSeasonal class
        Scanner sc = new Scanner(System.in);
        
        char season = sc.nextLine().charAt(0);
        int RoomTemperature = sc.nextInt();

        if(season == 'S') {
            System.out.println("Season: Summer");
            if(RoomTemperature > 28) {
                System.out.println("temperature: " + RoomTemperature +"C");
                System.out.println("Mode: High Cool");
            } else if(RoomTemperature > 23 && RoomTemperature < 28) {
                System.out.println("temperature: " + RoomTemperature +"C");
                System.out.println("Mode: Eco Cool");
            }else{
                System.out.println("temperature: " + RoomTemperature +"C");
                System.out.println("Mode:Fan Only");
            }
        } else if(season == 'W') {
            System.out.println("Season: Winter");
            if(RoomTemperature < 16) {
                System.out.println("temperature: " + RoomTemperature +"C");
                System.out.println("Mode: High Heat");
            } else if(RoomTemperature < 22 && RoomTemperature > 16) {
                System.out.println("temperature: " + RoomTemperature +"C");
                System.out.println("Mode: Eco Heat");
            }else{
                System.out.println("temperature: " + RoomTemperature +"C");
                System.out.println("Mode: Fan Only");
            }
        }else {
            System.out.println("Invalid season input");
        }

    }
}