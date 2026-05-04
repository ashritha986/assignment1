package arrays;

public class SecondSmallestELement {

	    public static void main(String[] args) {
	        int array[] = {10,20,90,40,50};
	        int smallest=array[0];
	        int index=0;
	        int secondSmallest=Integer.MAX_VALUE;
	        for(int i=0;i<array.length;i++){
	        if(array[i]<smallest){
	             secondSmallest = smallest;
	            smallest = array[i];
	            index = i;
	        }
	        
	  else if (array[i]<secondSmallest && array[i]!= smallest) {
	                secondSmallest = array[i];
	                index = i;
	                }
	        }
	        
	        System.out.println("the second smallest element in the array is "+secondSmallest+ " found at position "+index);
	            
	        
	       
	    }
	}


