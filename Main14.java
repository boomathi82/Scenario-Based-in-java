import java.util.Scanner;

class Main14{
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Vehicle Speed (km/h): ");
        int speed=sc.nextInt();

        if (speed>100)
            System.out.println("Overspeeding");
        else
            System.out.println("Speed is Within Limit");

        sc.close();
    }
}
