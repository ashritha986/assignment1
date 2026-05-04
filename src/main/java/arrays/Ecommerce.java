package arrays;
import java.util.Arrays;
class Ecommerce {
    public static void main(String[] args) {
       int productPrice[] ={100,120,45,1000,250,85,99,43};
       float newPrice[] = new float[productPrice.length];
       System.out.println("the original prices of products are "+Arrays.toString(productPrice));
       for(int i=0;i<productPrice.length;i++){
           newPrice[i] = (float)(0.1)*productPrice[i]+productPrice[i];
       }
       System.out.println("new product prices after discount are "+Arrays.toString(newPrice));
    }
}