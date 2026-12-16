import java.util.*;

public class m{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of students to check:");
        int num = sc.nextInt();
        
        for (int i = 1; i <= num; i++) {
            System.out.println("Enter student ID " + i + ":");
            int ID = sc.nextInt();
            
            // ???? ?-?? ?????? (power of 2) ???? ?? ????? ???? ????
            boolean isLucky = false;
            int power = 1;
            
            while (power <= ID) {
                if (power == ID) {
                    isLucky = true;
                    break;
                }
                // ???????? ????? ????? ???
                if (power > Integer.MAX_VALUE / 2) {
                    break;
                }
                power = power * 2;
            }
            
            if (isLucky) {
                System.out.println("Lucky ID");
            } else {
                System.out.println("Not Lucky");
            }
        }
    }
}