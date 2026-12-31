import java.util.TreeSet;

class Solution {
    public double[] medianSlidingWindow(int[] nums, int k) {
        TreeSet<Integer> left = new TreeSet<>((a, b) ->
            nums[a] == nums[b] ? Integer.compare(a, b)
                               : Integer.compare(nums[a], nums[b]));

        TreeSet<Integer> right = new TreeSet<>(left.comparator());

        double[] result = new double[nums.length - k + 1];

        for (int i = 0; i < nums.length; i++) {
            left.add(i);
            right.add(left.pollLast());

            if (right.size() > left.size()) {
                left.add(right.pollFirst());
            }

            if (i >= k - 1) {
                int start = i - k + 1;

                if (k % 2 == 1) {
                    result[start] = nums[left.last()];
                } else {
                    result[start] = ((long) nums[left.last()] 
                                   + nums[right.first()]) / 2.0;
                }

                if (!left.remove(start)) {
                    right.remove(start);
                }

                if (left.size() < right.size()) {
                    left.add(right.pollFirst());
                }
            }
        }

        return result;
    }
}