import java.sql.Array;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Задание №1");
        int[] whole = new int[] {1, 2, 3};
        double[] fractional = {1.57, 7.654, 9.986};
        int[] free = new int[10];
        System.out.println("Задание №2");
        System.out.println(Arrays.toString(whole));
        System.out.println(Arrays.toString(fractional));
        System.out.println(Arrays.toString(free));
        System.out.println("Задание №3");

        for (int i = 0; i < whole.length/2; i++) {
            int temp = whole[i];
            whole[i] = whole[whole.length - 1 - i];
            whole[whole.length - 1 - i] = temp;
        }
        System.out.println(Arrays.toString(whole));

        for (int i = fractional.length - 1; i >= 0; i--) {
            System.out.print(fractional[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println();

        for (int i = 0; i < free.length/2; i++) {
            int temp = free[i];
            free[i] = free[free.length - 1 - i];
            free[free.length - 1 - i] = temp;
        }
        System.out.println(Arrays.toString(free));

        System.out.println("Задание №4");
        for (int f = 0; f < whole.length; f++) {
            if (whole[f] % 2 != 0) {
                whole[f] += 1;
            }
        }
        System.out.println(Arrays.toString(whole));
    }
}