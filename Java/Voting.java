import java.util.Scanner;
class Voting{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age : ");
        int age = sc.nextInt();
        if(age>=18){
            System.out.print("you are eligible for Voting.");
         } else{
                System.out.print("you are not eligible for Voting.");
            }
            sc.close();
        }
    }
