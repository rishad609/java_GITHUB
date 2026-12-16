// solve of 3

import java.util.Scanner;

public class Task3{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String best = "";

        while (true) {

            String line = sc.nextLine();

            if (line.equals("stop")) {    

                break;
            }


            String clean = "";
            for (int i = 0; i < line.length(); i++) {

                char ch = line.charAt(i);
                if (Character.isLetter(ch)) {

                    clean = clean + Character.toUpperCase(ch);


                }
            }

            if (clean.length() > best.length()) {  

                best = clean;
            }
        }

        int power = 0;
        for (int i = 0; i < best.length(); i++) {
            power = power + best.charAt(i); 


        }

        System.out.println("Largest Spell : " + best);
        System.out.println("Power Level : " + power);
}
}