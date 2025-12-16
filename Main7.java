import java.util.Scanner;

class Main7{
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);

        int storedPIN = 1234;
        double balance = 5000;

        System.out.print("Enter ATM PIN: ");
        int enteredPIN = sc.nextInt();

        if (enteredPIN==storedPIN) {
            System.out.print("Enter Withdrawal Amount: ");
            double amount=sc.nextDouble();

            if (amount<=balance) {
                balance-=amount;
                System.out.println("Withdrawal Successful");
                System.out.println("Remaining Balance: "+balance);
            } else {
                System.out.println("Insufficient Balance");
            }
        } else{
            System.out.println("Incorrect PIN. Access Denied.");
        }

        sc.close();
    }
}
