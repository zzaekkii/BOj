import java.util.*;

class Solution {
    public int[] solution(int l, int r) {
        List<Integer> nums = new ArrayList<>();
        List<Integer> answer = new ArrayList<>();
        
        nums.add(5);
        for (int i = 0; i < nums.size(); i++) {
            int cur = nums.get(i);
            
            if (r < cur) {
                break;
            }
            
            if (l <= cur) {
                answer.add(cur);
            }
            
            nums.add(cur * 10);
            nums.add(cur * 10 + 5);
        }
        
        return answer.isEmpty()
            ? new int[]{-1}
            : answer.stream().mapToInt(x -> x).toArray();
    }
}