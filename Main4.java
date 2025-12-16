import java.util.Scanner;

class Main4{
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Temperature: ");
        double temp=sc.nextDouble();

        if (temp>100)
            System.out.println("Fever");
        else
            System.out.println("Normal Temperature");

        sc.close();
    }
}
