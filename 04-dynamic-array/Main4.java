import java.util.ArrayList;
import java.util.List;
class DynamicArray{
static int[] shrinkIfNeeded(int[] arr, int size) {
    if (size < arr.length / 4) {
        int[] smaller = new int[arr.length / 2];
        System.arraycopy(arr, 0, smaller, 0, size);
        return smaller;
    }
    return arr;
}

static int[] growIfNeeded(int[] arr, int size) {
    if (size == arr.length) {
        int[] bigger = new int[arr.length * 2];
        System.arraycopy(arr, 0, bigger, 0, size);
        return bigger;
    }
    return arr;
}
   public static void main(String args[]) { 
        ArrayList<Integer> list = new ArrayList<>(); 
        list.add(1);
        list.add(2);
        list.add(5);

System.out.println(list);

    ArrayList<String> fruits = new ArrayList<>();
    fruits.add("Apple");
    fruits.add("Banana");
    fruits.remove("Apple");
    System.out.println(fruits);

    ArrayList<Integer> nums = new ArrayList<>();
    for(int i = 0 ; i < 15;i++){
        nums.add(i);
    }
    for(int j = 0; j < 5;j++){
        nums.add(j);
    }
    System.out.println(nums.size());
    
 ArrayList<String> names = new ArrayList<>(List.of("Ali","Ahmed","Sara")) ;
   System.out.println(names.get(1));

   names.set(1, "Zain");
   System.out.println(names);

   ArrayList <Integer> n = new ArrayList<>(5);
   System.out.println(n.size());
   n.add(1);
   n.add(2);
   n.add(3);
   n.add(4);
   n.add(5);
   n.add(6);

   System.out.println(n.size());
}}