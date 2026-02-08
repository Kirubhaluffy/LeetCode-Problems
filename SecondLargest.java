public class SecondLargest {
    int secondLargest(int[] nums) {
        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > largest) {
                second = largest;
                largest = nums[i];
            } else if (nums[i] > second && nums[i] != largest) {
                second = nums[i];
            }
        }

        return second;
    }

    public static void main(String[] args) {
        SecondLargest s = new SecondLargest();
        int[] nums = {1, 5, 5, 10, 10};
        System.out.println(s.secondLargest(nums));
    }
}
