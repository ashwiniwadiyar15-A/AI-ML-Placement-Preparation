import java.util.Scanner;
class LargestNumber{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter first number : ");
        int num1 = sc.nextInt();
        System.out.print("enter second number : ");
        int num2 = sc.nextInt();
        if(num1>num2){
            System.out.println(num1 + " is Largest number.");

        }else if(num1<num2){
            System.out.println(num2 + " is Largest number. ");

        }else{
            System.out.println("Both numbers are equal.");
        }
        sc.close();
    }
}