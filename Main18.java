import java.util.Scanner;

class Main18{
    public static void main(String[]args) {
        Scanner sc=new Scanner(System.in);
        int usage=sc.nextInt();
        if (usage<=50){
            System.out.println("Low Data");
        } else if(usage<100){
            System.out.println("Half Consumed");
        } else{
            System.out.println("Data Over");
        }

        sc.close();
    }
}
