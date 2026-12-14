/* A Methode is a block of code that performs a specific task  */




import java.util.*;
public class Methode1{
    public static void main (String[]args){
        String name ="David off";
        String word = "Believe in you're halfway there";

/* length() method */
System.out.println("total charecters = "+word.length());

/* charAt() method  */
System.out.println(name.charAt(3));

//printing every charecter
for(int i=0; i<name.length();i++){
    System.out.println(name.charAt(i));
}
    }
}