   /* Finding Non-Repeating Character : Given a String containing lowercase nglish letters, the task is to find the first non-repeating character. If there 5 no such character, return '$'.  */
import java.util.*;
public class problem_non_repearing_charecter {
public static void main(String[]args){

Scanner sc = new Scanner(System.in);
String input = sc.nextLine();
char result = '$';


for(int i=0;i<input.length();i++){
    char current=input.charAt(i);


    boolean isRepeating=false;

    for(int j=0;j<input.length();j++){
        if (i!=j && input.charAt(j)==current){
            isRepeating=true;
            break;

        }
     if (!isRepeating){
        result=current;
        break;

     }   
    
System.err.println(result);

    }
}


}
    
}
