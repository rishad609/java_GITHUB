//Solve of 4

import java.util.Scanner;

public class task4{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Fan Message: ");
        String msg = sc.nextLine();

        // remove ! and . so "MADRID!" becomes "MADRID"
        msg = msg.replace("!", "").replace(".", "");

        String[] words = msg.split(" ");

        int madrid = 0;
        int bayern = 0;
        boolean close = false;
        boolean destroy = false;

        for (int i = 0; i < words.length; i++) {
            String w = words[i];

            if (w.equalsIgnoreCase("Madrid")) madrid++;
            if (w.equalsIgnoreCase("Bayern")) bayern++;
            if (w.equalsIgnoreCase("close")) close = true;
            if (w.equalsIgnoreCase("destroy")) destroy = true;
        }
        if (madrid > bayern) {
            System.out.println("Madrid Supporter");
        } else if (bayern > madrid) {
            System.out.println("Bayern Supporter");
        } else {
            System.out.println("Neutral");
        }

        // line 2: type of match
        if (close) {
            System.out.println("Fan expect a close match");
        } else if (destroy) {
            System.out.println("Fan expects a dominating victory!");
        } else {
            System.out.println("Hard to read the fan sentiment");
        }
    }
}
