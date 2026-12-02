public class Main2 {
   
    public void log(int[] numbers) {
        for (int first : numbers) {
        for(int second: numbers)
        for (int third : numbers) {
            System.out.println(first + "   "+ second +"  "+ third);
        }
    }
    }

    public static void main(String[] args) {
        Main2 demo = new Main2();

        int[] data = {1,0 };
        demo.log(data);
    }
}
