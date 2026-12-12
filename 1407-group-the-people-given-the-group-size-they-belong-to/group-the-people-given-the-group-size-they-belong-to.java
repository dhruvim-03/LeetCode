import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public List<List<Integer>> groupThePeople(int[] groupSizes) {
        Map<Integer, List<Integer>> buckets = new HashMap<>();
        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < groupSizes.length; i++) {
            int size = groupSizes[i];
            List<Integer> group = buckets.computeIfAbsent(size, k -> new ArrayList<>());
            group.add(i);

            if (group.size() == size) {
                result.add(group);
                buckets.put(size, new ArrayList<>());
            }
        }

        return result;
    }
}