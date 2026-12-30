import java.util.*;
public class taskb {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        boolean check = isPerfect(num);

        System.out.println(check);

    }


    public static boolean isPerfect(int num) {

        if (num <= 1) return false;


        int a=0;
    for(int i=1;i<num;i++){
       
        if(num%i==0){
            a=a+i;

        }

    }
    if(a==num){return true;}
    return false;


    }}



















    
}
