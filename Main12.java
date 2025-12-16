import java.util.Scanner;

class Main12{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Battery Percentage: ");
        int battery=sc.nextInt();
        if (battery >= 80)
            System.out.println("Battery Full");
        else if (battery >= 30)
            System.out.println("Battery Moderate");
        else
            System.out.println("Battery Low");

        sc.close();
    }
}
