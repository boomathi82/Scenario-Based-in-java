import java.util.Scanner;

class Main2{
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Age: ");
        int age=sc.nextInt();

        if (age>=60)
            System.out.println("Eligible for Senior Citizen Benefits");
        else
            System.out.println("Not Eligible for Senior Citizen Benefits");

        sc.close();
    }
}
