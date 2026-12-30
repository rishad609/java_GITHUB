import java.util.*;
public class 1A {
    public static void main(String[]args){
        isPrime();

    }


    public static boolean isPrime(){
        Scanner Sc = new Scanner(System.in);
        int num=sc.nextInt();

        for(int i =2;i<num;i++){


            if(num%i==0){
                int isRight=false;
                System.out.println(isRight);
            }

            else{System.out.println(!isRight);}

        }


    }

    
}
