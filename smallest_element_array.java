public class smallest_element_array {
    public static void main(String[] args) {
        int[] arr = { 34, 67, 23, 89, 12, 90, 45 };
        int smallele = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < smallele) {
                smallele = arr[i];
            }
        }
        System.out.println("Smallest element in the array is: " + smallele);
    }
}
