import java.util.Scanner;

public class DragonGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // শুরুতে এনার্জি (E) এবং নদীর সংখ্যা (N) ইনপুট নেওয়া
        System.out.print("Energy (E): ");
        int E = scanner.nextInt();
        
        System.out.print("Number of River (N): ");
        int N = scanner.nextInt();

        boolean isTired = false; // চারম্যান্ডার ক্লান্ত হয়েছে কি না, তা ট্র্যাক করার জন্য

        // লুপটি ১ নম্বর নদী থেকে শুরু করে N নম্বর নদী পর্যন্ত চলবে
        for (int i = 1; i <= N; i++) {
            // লুপের ভেতরে প্রতিবার D এর মান ইনপুট নেওয়া হচ্ছে
            System.out.print("Enter River Distance D" + i + ": ");
            int D = scanner.nextInt();

            // এনার্জি খরচ হিসাব করা
            int cost;
            if (D <= 5) {
                cost = 2;
            } else {
                cost = D / 2; // জাভায় int দিয়ে ভাগ করলে স্বয়ংক্রিয়ভাবে পূর্ণসংখ্যা (whole number) আসবে
            }

            // মোট এনার্জি থেকে খরচ বাদ দেওয়া
            E = E - cost;

            // এনার্জি শূন্যের নিচে চলে গেলে লুপ থামিয়ে দেওয়া
            if (E < 0) {
                System.out.println("Tired at River " + i);
                isTired = true;
                break; // চারম্যান্ডার ক্লান্ত, তাই break দিয়ে লুপ থেকে বের হয়ে যাচ্ছি
            }
        }

        // লুপ শেষ হওয়ার পর যদি সে ক্লান্ত না হয়ে থাকে (অর্থাৎ সব নদী পার হয়েছে)
        if (!isTired) {
            System.out.println("All Done");
            System.out.println(E + " energy Left");
        }

        scanner.close();
    }
}