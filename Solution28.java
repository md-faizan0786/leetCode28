class Solution28 {
    public int search(int[] nums, int target) {
        int start = 0;
        int end = nums.length-1;

        while(start<=end) {
            int mid = (start + end)/2;

            if(nums[mid]==target) {
                return mid;
            } else if(target<nums[mid]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {

        Solution28 sol = new Solution28();
        int nums[] = {-2, 0, 3, 5, 9, 12};
        int target = 9;
        int result = sol.search(nums, target);
        System.out.println("Target element is: " + result);
    }
}