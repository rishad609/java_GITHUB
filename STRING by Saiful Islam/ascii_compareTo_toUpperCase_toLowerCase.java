public class ascii_compareTo_toUpperCase_toLowerCase{
    public static void main (String[]args){

        //charecter to ASCII
        char ch ='A';
        int ascii =(int)ch;
        System.out.println("ASCII= "+ascii);

        //ASCII to charecter
       
        char ch1= (char)66;
        System.out.println("Charecter = "+ch1);


        //compareTo method
          //first different charecter নিয়ে কাজ করে
        String Word = "CONET"; //O=79
        String Word1 = "CRONT"; //R=82

        System.out.println(Word.compareTo(Word1));//79-82

        //toLowerCase and toUpperCase
        String name = "Mr.Rishad";
        System.out.println(name.toUpperCase());





    }  
}
