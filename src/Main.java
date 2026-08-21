import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

//task 1.1
        int[] weight = new int[3];
        weight[0] = 1;
        weight[1] = 2;
        weight[2] = 3;


//task 1.2
        double[] wallou = new double[10];
        wallou[0] = 1.57;
        wallou[1] = 7.654;
        wallou[2] = 9.986;

//task 1.3
        String[] words = {"sub", "kernel", "weAre"};

//task 2
        int[] pillon = new int[] {3214, 1235, 5685};
        //1.1
        System.out.println(Arrays.toString(weight));
        //1.2
        System.out.println(Arrays.toString(words));
        //1.3
        System.out.println(Arrays.toString(wallou));
        //2
        System.out.println(Arrays.toString(pillon));
//task 3
        // Для массива weight
        for (int i = weight.length - 1; i >= 0; i--) {
            System.out.print(weight[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println();

        // Для массива wallou
        for (int i = 2; i >= 0; i--) {
            System.out.print(wallou[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println();

        // Для массива words
        for (int i = words.length - 1; i >= 0; i--) {
            System.out.print(words[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println();

        // Для массива pillon
        for (int i = pillon.length - 1; i >= 0; i--) {
            System.out.print(pillon[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println();

//task 4
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

          for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 != 0) {
                numbers[i] = numbers[i] + 1;
            }
        }
        System.out.println(Arrays.toString(numbers));



    }
    }

