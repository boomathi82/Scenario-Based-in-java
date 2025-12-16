import java.util.Scanner;
class Main3{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Battery Percentage: ");
        int battery=sc.nextInt();

        if (battery<20)
            System.out.println("Low Battery");
        else if (battery<80)
            System.out.println("50% Consumed");
        else
            System.out.println("Battery Full");

        sc.close();
    }
}
