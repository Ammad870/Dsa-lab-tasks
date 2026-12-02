public class Main13 {

    public int sum(int[] numbers) {
        for (int i = 1; i < numbers.length; i++) {
            numbers[0] += numbers[i];
        }

        return numbers[0];
    }

    public static void main(String[] args) {
        int[] data = {4, 8, 15, 16};

        Main13 demo = new Main13();

        System.out.println("Sum = " + demo.sum(data));
    }
}
