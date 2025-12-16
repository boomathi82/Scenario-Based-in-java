import java.util.Scanner;

class Main15{
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        String mobile=sc.nextLine();
        if (mobile.length()==10) {
            System.out.println("Valid Number");
        } else {
            System.out.println("Invalid Number");
        }

        sc.close();
    }
}
