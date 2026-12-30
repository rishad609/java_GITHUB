/* Write a Java program that takes a String as input from the user,removes the characters at even index and
prints the resulting String in uppercase without using the built-in function upper().
 */

public class problem2 {
public static void main (String[]args){
String word="Rakibujjaman Rishad";
int leng = word.length();
String newWord="";

for(int i=0; i<leng; i++){

    char ch =word.charAt(i);

    if(ch==' '){
        newWord=newWord+ch;
    }
    else if(i%2==0){


    }

    else{

        int convert =(int)ch;

        if (convert>=97&& convert<=122){

            int ascii = convert-32;
            newWord=newWord+(char)ascii;}

            else{
                newWord=newWord+ch;
            }
        


    }

}

System.out.println(newWord);


}
    
}
