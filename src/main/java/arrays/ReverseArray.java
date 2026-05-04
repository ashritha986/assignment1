package arrays;

import java.util.Arrays;
class ReverseArray {
    public static void main(String[] args) {
     int array[] = {2,5,3,4,6,7,9,1};
     int len = array.length;
     int revArray[] = new int[array.length];
     for(int i=0;i<array.length;i++){
         revArray[i] = array[len-1];
         len--;
     }
     System.out.println("Array in reverse order is "+Arrays.toString(revArray));
     
    }
}
