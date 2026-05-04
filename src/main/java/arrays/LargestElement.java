package arrays;

class Largest {
	
	public void largest() {
		int array[] = {10,43,23,54,21,76,87,53};
		int n = array.length;
		int largest = array[0];
		for(int i : array){
			if(i>largest) {
				largest = i;
				
			}
			
		}
		System.out.println("The largest element in array is "+largest);
	}

}
public class LargestElement{
	public static void main(String args[]) {
		Largest large = new Largest();
		large.largest();
	}
}