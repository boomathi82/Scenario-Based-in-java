import java.util.Scanner;

class Main16{
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        String day=sc.nextLine().toLowerCase();
        if (day.equals("saturday") || day.equals("sunday")) {
            System.out.println("Ticket Price: 200");
        } else {
            System.out.println("Ticket Price: 150");
        }

        sc.close();
    }
}
