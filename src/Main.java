import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        int[][] dices = new int[6][6];
        int rolls = 100;

        for(int i = 0; i < rolls; i++) {
            int num1 = random.nextInt(6);
            int num2 = random.nextInt(6);
            dices[num1][num2]++;
        }
        System.out.println("Dice probabilities!");
        System.out.printf("%-4s %-4d %-4d %-4d %-4d %-4d %-4d\n", "", 1, 2, 3, 4, 5, 6);
        for(int i = 0; i < 6; i++) {
            System.out.printf("%-5d", i+1);
            for (int j = 0; j < 6; j++) {
                System.out.printf("%-5d", dices[i][j]);
            }
            System.out.println();
        }
    }
}
