public class prefix_sum {

    public static void prefix(int arr[]) {

        int currsum;
        int maxsum = Integer.MIN_VALUE;

        // Create prefix array
        int prefix[] = new int[arr.length];

        prefix[0] = arr[0];

        for (int i = 1; i < prefix.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        // Find maximum subarray sum
        for (int i = 0; i < arr.length; i++) {

            int start = i;

            for (int j = i; j < arr.length; j++) {

                int end = j;

                // Prefix sum formula
                currsum = (start == 0)
                        ? prefix[end]
                        : prefix[end] - prefix[start - 1];

                System.out.println("Current Sum = " + currsum);

                // Update max sum
                if (maxsum < currsum) {
                    maxsum = currsum;
                }
            }
        }

        System.out.println("Maximum Sum = " + maxsum);
    }

    public static void main(String args[]) {

        int arr[] = {1, -2, 6, -1, 3};

        prefix(arr);
    }
}
