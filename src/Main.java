import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello Mentor");
        System.out.println();

        System.out.println("Задача№1");
        int[] inputArray1 = {10, 20, 30, 40, 50};
        int sum = 0;
        int max = inputArray1[0];
        int min = inputArray1[0];
        for (int i : inputArray1) {
            sum += i;
        }
        double middle = (double) sum / inputArray1.length;
        for (int i : inputArray1) {
            if (i > max) {
                max = i;
            }
        }
        for (int i : inputArray1) {
            if (i < min) {
                min = i;
            }
        }
        double[] outputArray1 = {sum, max, min, middle};

        System.out.println(Arrays.toString(inputArray1));
        System.out.println(Arrays.toString(outputArray1));
        System.out.println();

        System.out.println("Задача№2");
        int[] inputArray2 = {10, 20, 32, 40, 50};
        int element = 0;
        float[] outputArray2 = new float[5];
        for (float pay : inputArray2) {
            float tax = pay * 0.13f;
            outputArray2[element] = tax;
            element++;
        }
        System.out.println(Arrays.toString(inputArray2));
        System.out.println(Arrays.toString(outputArray2));
        System.out.println();

        System.out.println("Задача№3");
        int[] inputArray3 = {2500, 4000, 6000, 8000, 450};
        boolean[] outputArray3 = new boolean[5];
        int index = 0;
        for (int bonus : inputArray3) {
            if (bonus > 5000) {
                outputArray3[index] = true;

            } else {
                outputArray3[index] = false;
            }
            index++;
        }
        System.out.println(Arrays.toString(inputArray3));
        System.out.println(Arrays.toString(outputArray3));
        System.out.println();

        System.out.println("Задача№4");
        int [] inputArray4 = {400, 400, 400, -400, 400};
        boolean outputArray4 = true;

        for (int value : inputArray4) {
            if (value < 0) {
                outputArray4 = false;
                break;
            }
        }
        System.out.println(Arrays.toString(inputArray4));
        System.out.println(outputArray4);
        System.out.println();

        System.out.println("Задача№5");
        int[] inputArray5 = {25, -40, 60, -450, 987};
        int outputArray5 = 0;
        for (int i : inputArray5) {
                if (i > 0) {
                    outputArray5++;
            }
        }
        System.out.println(Arrays.toString(inputArray5));
        System.out.println(outputArray5);
        System.out.println();
        System.out.println("Finished! Thanks!");
    }
}