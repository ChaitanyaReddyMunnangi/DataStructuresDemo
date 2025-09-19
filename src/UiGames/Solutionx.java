package UiGames;

import java.util.Scanner;
public class Solutionx {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int low = 1, high = 100;
        System.out.println("Think of a number between 1 and 100.");
        System.out.println("I will try to guess it using binary search!");
        System.out.println("When I guess, respond with:");
        System.out.println("'L' if your number is lower, 'H' if higher, 'C' if correct.");

        while (low <= high) {
            int mid = low + (high - low) / 2;
            System.out.println("Is your number " + mid + "? (L/H/C)");
            char response = sc.next().charAt(0);

            if (response == 'C' || response == 'c') {
                System.out.println("Yay! I guessed your number correctly: " + mid);
                break;
            } else if (response == 'L' || response == 'l') {
                high = mid - 1;
            } else if (response == 'H' || response == 'h') {
                low = mid + 1;
            } else {
                System.out.println("Invalid input. Please enter L, H, or C.");
            }
        }

        sc.close();
    }
}