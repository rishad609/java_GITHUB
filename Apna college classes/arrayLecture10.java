/* Take An array as input from user. Search for a given number and print the index at which it occurs */
import java.util.*;
public class arrayLecture10{
    public static void main (String[]args){
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int number[] = new int[size];

        //input 
        for(int i=0;i<size;i++){
            number[i]=sc.nextInt();
        }

int x = sc.nextInt(); //findding digit

//output
for(int i =0; i<number.length;i++){
    if (x==number[i]){
    System.out.println(i);}
}

    }
}