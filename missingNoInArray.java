public class missingNoInArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 5};
        int missingNumber = findMissingNumber(arr);
        System.out.println("The missing number is: " + missingNumber);
    }

    private static int findMissingNumber(int[] arr) {
        int n = arr.length + 1; // Since one number is missing
        int totalSum = n * (n + 1) / 2; // Sum of first n natural numbers
        int arraySum = 0;

        for (int num : arr) {
            arraySum += num;
        }

        return totalSum - arraySum; // The missing number
    }
}
