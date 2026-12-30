public class ArraySearch {
    public static void main(String[]args){
        int[]numbers={10, 20, 30, 40, 50};
        int targest=30;
        boolean found=false;
        for(int i=0; i<numbers.length; i++){
            if( numbers[i]==targest){
                found=true;
                break;
            }
        }
        if (found){
            System.out.println("Element found");
        } else {
            System.out.println("Element not found");
        }

    }
}
