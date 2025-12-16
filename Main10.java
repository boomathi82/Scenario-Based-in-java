import java.util.Scanner;

class Main10{
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Purchase Amount: ");
        double amount=sc.nextDouble();
        double discount;

        if (amount<1000)
            discount=amount*0.05;
        else if (amount<5000)
            discount=amount*0.10;
        else
            discount=amount*0.20;

        double finalAmount=amount-discount;

        System.out.println("Discount: "+discount);
        System.out.println("Amount to Pay: "+finalAmount);

        sc.close();
    }
}
