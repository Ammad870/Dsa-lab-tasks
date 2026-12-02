
public class Main12 {

    public int[] doubleAll(int[] numbers) {
        // O(n) space -- a brand-new array proportional to the input size
        int[] result = new int[numbers.length];

        for (int i = 0; i < numbers.length; i++) {
            result[i] = numbers[i] * 2;
        }

        return result;
    }

    public static void main(String[] args) {
        Main12 demo = new Main12();

        int[] data = {1, 2, 3};
        int[] result = demo.doubleAll(data);

        System.out.println("Input: " + java.util.Arrays.toString(data));
        System.out.println("Output: " + java.util.Arrays.toString(result));
    }
}
