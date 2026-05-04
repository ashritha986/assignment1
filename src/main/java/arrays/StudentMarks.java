package arrays;

import java.util.Arrays;

class StudentMarks {
    public static void main(String[] args) {
      int marks[] = {21,54,23,45,98,76,12,65};
      int sum=0;
      int largest = marks[0];
      int avg =0;
      int count =0;
      int aboveAvg[] = new int[marks.length];
      for(int i =0;i<marks.length;i++){
          if(marks[i]>largest){
              largest = marks[i];
          }
          sum += marks[i];
          avg = sum/(marks.length-1);
          
      }
      System.out.println(" Average marks of students is "+avg);
      System.out.println(" The highest marks among all the students is "+largest);
      for(int i=0;i<marks.length;i++){
          if(marks[i]>avg){
              aboveAvg[count] = marks[i];
              count++;
          }
      }
      System.out.println(" No. of students who scored above average marks are " +count+ " They are "+Arrays.toString(Arrays.copyOf(aboveAvg,count)));
    }
}

