public class Main {
   
    public void log(String[] numbers) {
        for (String first : numbers) {
        for(String second: numbers)
        for (String third : numbers) {
            System.out.println(first + "   "+ second +"  "+ third);
        }
    }
    }

    public static void main(String[] args) {
        Main demo = new Main();

        String[] data = {"T","F" };
        demo.log(data);
    }
}