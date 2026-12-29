//Convert all lowercase charecter of a word to uppercase

public class problem1 {
    public static void main (String[]args){

        String word = "aBcDeFgH";
       String newWord="";
       int leng = word.length();


       for(int i=0;i<leng;i++){

        char ch = word.charAt(i);
        int convert = (int)ch ; //convert to ASCII;97


        if (convert>=97&&convert<=122){

            int ascii= convert-32; //97-32=65
            newWord=newWord+(char)ascii;
         }

         else{
            newWord= newWord+ch; 
         }

       }

       System.out.println(newWord);






    }
    
}
