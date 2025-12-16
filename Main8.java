import java.util.Scanner;

class Main8{
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);

        double balance=10000;

        System.out.print("Enter Withdrawal Amount: ");
        int amount=sc.nextInt();

        if (amount<=balance && amount%100==0) {
            System.out.println("Withdrawal Approved");
            balance -= amount;
            System.out.println("Remaining Balance: "+balance);
        } else {
            System.out.println("Invalid Withdrawal Amount");
        }

        sc.close();
    }
}

