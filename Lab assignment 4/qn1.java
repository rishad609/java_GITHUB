//ANSWER OF 1

import java.util.*;
public class qn1{
  public static void main(String[]args){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter number of weeks");
  int W =sc.nextInt();
  
  int STRL=0;

  for(int i=1;i<=W;i++){ 
       int n=i;
      
       //output: 1, 2, 3, 4, 5,....W
       
        int sum = n * (n + 1) / 2;
        System.out.println(sum);
       
        STRL = ((-1)*sum)-sum;
         
  }
System.out.println("STRL="+STRL);
    
  }}
