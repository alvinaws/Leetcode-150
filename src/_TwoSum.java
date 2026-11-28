import java.util.HashMap;
import java.util.Map;

public class _TwoSum {
    static void main(String[] args) {
        int[] numbers = {1,2,3,4};
        int target = 3;
        System.out.println(twoSum(numbers, target));
    }

    public static int[] twoSum(int[] numbers, int target) {
        Map<Integer,Integer> map = new HashMap<>();
        for (int i=0; i<numbers.length; i++) {
            int re = target - numbers[i];
            if (map.containsKey(re)) {
                return new int[]{map.get(re),i};
            }
            map.put(numbers[i], i);
        }
        return null;
    }
}
