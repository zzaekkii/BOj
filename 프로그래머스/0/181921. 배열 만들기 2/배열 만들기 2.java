import java.util.*;
import java.io.*;

class Solution {
    public int[] solution(int l, int r) {
        List<String> arr = new ArrayList<>();
        arr.add("5");
        
        for (int i = 0; arr.get(i).length() < 7; i++) {
            String cur = arr.get(i);
            arr.add(cur + "0");
            arr.add(cur + "5");
        }
        
        List<Integer> nums = new ArrayList<>();
        for (String s : arr) {
            nums.add(Integer.parseInt(s));
        }
        Collections.sort(nums);
        
        List<Integer> answer = new ArrayList<>();
        for (int n : nums) {
            if (n < l) {
                continue;
            }
            if (n > r) {
                break;
            }
            
            answer.add(n);
        }
        
        if (answer.isEmpty()) {
            return new int[]{-1};
        }
        
        return answer.stream()
            .mapToInt(x -> x)
            .toArray();
    }
}