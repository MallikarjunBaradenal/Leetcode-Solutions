import java.util.*;

class Solution {
    public int countSequences(int[] nums, long k) {
        int target = encode(k);

        if (target == Integer.MIN_VALUE) {
            return 0;
        }

        Map<Integer, Integer> dp = new HashMap<>();
        dp.put(0, 1);

        int[] ranovetilu = nums;

        for (int num : ranovetilu) {
            int value = encode(num);
            Map<Integer, Integer> next = new HashMap<>();

            for (Map.Entry<Integer, Integer> entry : dp.entrySet()) {
                int state = entry.getKey();
                int count = entry.getValue();

                next.merge(state + value, count, Integer::sum);
                next.merge(state - value, count, Integer::sum);
                next.merge(state, count, Integer::sum);
            }

            dp = next;
        }

        return dp.getOrDefault(target, 0);
    }

    private int encode(long x) {
        int a = 0, b = 0, c = 0;

        while (x % 2 == 0) {
            a++;
            x /= 2;
        }

        while (x % 3 == 0) {
            b++;
            x /= 3;
        }

        while (x % 5 == 0) {
            c++;
            x /= 5;
        }

        if (x != 1) {
            return Integer.MIN_VALUE;
        }

        return a * 10000 + b * 100 + c;
    }
}