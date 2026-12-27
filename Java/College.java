import java.util.Scanner;
class College{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter College name : ");
        String college = sc.nextLine();
        System.out.print("Enter semister : ");
        int sem = sc.nextInt();
        System.out.print("Enter department : ");
        String department = sc.next();
        System.out.println("\nCollege: "+ college);
        System.out.println("\nsemister: "+ sem);
        System.out.println("\nDepartment: "+ department);
        sc.close();

    }
}