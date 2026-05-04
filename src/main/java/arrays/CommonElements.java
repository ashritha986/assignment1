package arrays;
import java.util.Arrays;
class CommonElements {
    public static void main(String[] args) {
      int array1[] = {21,54,23,45,98,76,12,65};
      int array2[] = {54,42,98,67,12,21,89,13};
      int common[] = new int[array1.length];
      int count =0;
      
      for(int i=0;i<array1.length;i++){
          for(int j=0;j<array2.length;j++){
              if(array1[i] == array2[j]){
              common[count] = array1[i]; 
               count++;
              }
          }
      }
      System.out.println("The common elements in both arrays are "+Arrays.toString(Arrays.copyOf(common,count)));
    }
}
