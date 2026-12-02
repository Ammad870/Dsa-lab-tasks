public class Main3 {

    // Version A: O(n) time, O(1) space -- reverses in place
    public void reverseInPlace(int[] numbers) {
        int left = 0, right = numbers.length - 1;

        while (left < right) {
            int temp = numbers[left];
            numbers[left] = numbers[right];
            numbers[right] = temp;

            left++;
            right--;
        }
    }

    // Version B: O(n) time, O(n) space -- builds a brand-new reversed array
    public int[] reverseNewArray(int[] numbers) {
        int[] result = new int[numbers.length];

        for (int i = 0; i < numbers.length; i++) {
            result[i] = numbers[numbers.length - 1 - i];
        }

        return result;
    }
}
