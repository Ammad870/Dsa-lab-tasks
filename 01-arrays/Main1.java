public class Main1 {
    public void log(int[] numbers, String[] names) {
        for (int number : numbers) {
            System.out.println(number);
        }
        System.out.println("");
        for (String name : names) {
            System.out.println(name);
        }
    }

    public static void main(String[] args) {
        Main1 demo = new Main1();

        int[] numbers = { 5, 10, 15 };
        String[] names = { "Ana", "Boy", "Cit" };

        demo.log(numbers, names);
    }
}