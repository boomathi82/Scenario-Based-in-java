import java.util.Scanner;

class Main{
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Bill Amount: ");
        double bill=sc.nextDouble();
        double discount;

        if (bill<1000)
            discount=bill*0.05;
        else if (bill < 5000)
            discount=bill*0.10;
        else
            discount=bill*0.15;

        double finalAmount=bill-discount;

        System.out.println("Discount:"+discount);
        System.out.println("Final Amount to Pay: "+finalAmount);

        sc.close();
    }
}