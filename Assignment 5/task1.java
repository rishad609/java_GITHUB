//Solve of 1

import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Message: ");
        String s = sc.nextLine();

        int max = 0;

        for (int i = 0; i < s.length() - 1; i++) {
        char first = s.charAt(i);


        char second = s.charAt(i + 1);

            if (Character.isDigit(first) && Character.isDigit(second)) {

                boolean leftOk = (i == 0) || !Character.
                
                isDigit(s.charAt(i - 1));
                boolean rightOk = (i + 2 >= s.length()) || 
                
                !Character.isDigit(s.charAt(i + 2));

                if (leftOk && rightOk) {
                    int number = (first - '0') * 10 + (second - '0');


                    if (number > max) {
                        max = number;
                    }}
            }}

        System.out.println("2-Digit PIN: " + max);
    }}