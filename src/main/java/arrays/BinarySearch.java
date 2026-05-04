package arrays;
import java.util.Arrays;
import java.util.Scanner;

 public class BinarySearch{
    void binarySearch(){
     int array[] = {10,30,20,40,12};
       Arrays.sort(array);  //sorting
       System.out.println(Arrays.toString(array));
       int low =0, high = array.length-1;
       boolean found =false;
       System.out.println("enter element to search");
       Scanner sc = new Scanner(System.in);
       int element = sc.nextInt();
       while(low<=high){
           int mid = (low+high)/2;
           if(array[mid]==element){
               System.out.println("element found at "+mid);
               found = true;
               break;
           }
           else if(element<array[mid]){
               high=mid-1;
           }
           else{
               low=mid+1;
           }
       
       }
    
 
   if(found == false){
       System.out.println("element not found");
   }  
    }
}
  class Main{
       public static void main(String args[]){
         BinarySearch search = new BinarySearch();
          search.binarySearch();
       }
}

