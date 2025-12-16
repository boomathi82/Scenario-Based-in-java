import java.util.Scanner;

class Main13{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Passenger Age: ");
        int age = sc.nextInt();
        int price;
        if (age<12)
            price=50;
        else if (age<60)
            price=100;
        else
            price=70;
        System.out.println("Ticket Price: ₹"+price);

        sc.close();
    }
}
