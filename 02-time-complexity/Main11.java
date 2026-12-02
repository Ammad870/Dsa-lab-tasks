public class Main11{
   
    public int sum(int[] numbers) {
        int total = 0;
        for (int number : numbers) {
            total += number;
     }
        return total;
    }

    public static void main(String[] args) {
        Main11 demo = new Main11();
        int[] data = {4,8,15,16 };
        int total = demo.sum(data);
        System.out.println("Sum = " + total);    
    }
}
