package arrays;

import java.util.Scanner;
import java.util.Arrays;
class EvenOdd {
    public static void main(String[] args) {
       int array[] = {1,45,34,78,93,32,90,16,17,23};
       int n = array.length;
       int even = 0, odd = 0;
       int evenArray[] = new int[n];
       int oddArray[] = new int[n];
       for(int i=0;i<array.length;i++){
           if(array[i]%2==0){
               evenArray[even] = array[i];
               even++;
           }
           
           else{
               oddArray[odd] = array[i];
               odd++;
           }
       }
       System.out.println("total even numbers are "+even);
       System.out.println("They are "+Arrays.toString(Arrays.copyOf(evenArray,even)));
       System.out.println("total odd numbers are "+odd);
       System.out.println("They are "+Arrays.toString(Arrays.copyOf(oddArray, odd)));
       
    }
}
