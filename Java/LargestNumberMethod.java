public class LargestNumberMethod {
    public static int findLargest(int a, int b){
        if(a>b){
            return a;

        }else{
            return b;
        }
    }
        public static void main(String[]args){
          System.out.println("Largest number:" +findLargest(15,25));
        }
    
}
