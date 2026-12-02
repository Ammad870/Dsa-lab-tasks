public class Main16 {

    public int sum(int[] numbers) {
        int total = 0;
        for (int i = 0; i < numbers.length; i++) {
            total += numbers[i];
        }
        return total;
    }

    public static void main(String[] args) {
        int[] data = {4, 8, 15, 16};

        Main16 demo = new Main16();

        System.out.println("Sum = " + demo.sum(data));
    }
}