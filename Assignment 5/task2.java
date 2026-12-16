//Solve of 2

import java.util.Scanner;

public class task2 {
    static boolean isVowel(char ch) {
        return "aeiouAEIOU".indexOf(ch) != -1;
    }

    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

      char[] c = s.toCharArray();
       
      int i = 0;
       
      
      int j = c.length - 1;

        while (i < j) {
            
            while (i < j && !isVowel(c[i])) i++;   


            while (i < j && !isVowel(c[j])) j--; 

            char temp = c[i];                  
            c[i] = c[j];
            c[j] = temp;

            i++;
            j--;
  }

System.out.println(new String(c));
}
}
