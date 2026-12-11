public class Main {
    public static void main(String[] args) {
        NDArray<Integer> intArray = new NDArray<>(new int[]{2, 3, 4});
        intArray.assign(new int[]{1, 2, 3}, 199);
        System.out.println(intArray.read(new int[]{1, 2, 3})); // 199

        NDArray<String> strArray = new NDArray<>(new int[]{2, 2});
        strArray.assign(new int[]{0, 1}, "Hello");
        System.out.println(strArray.read(new int[]{0, 1})); // Hello

        // Error testing
        try {
            strArray.read(new int[]{0, 5});
        } catch (IllegalArgumentException e) {
            System.out.println("Caught error: " + e.getMessage());
        }
    }
}