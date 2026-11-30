import java.util.*;

class Solution {
    public int[] solution(int[] arr, int[] query) {
        List<Integer> answer = new ArrayList<>();
        for (int n : arr) {
            answer.add(n);
        }
        
        for (int i = 0; i < query.length; i++) {
            int curIdx = query[i];
            
            if (i % 2 == 0) {
                answer = answer.subList(0, curIdx + 1);
            }
            else {
                answer = answer.subList(curIdx, answer.size());
            }
        }
        
        return answer.stream()
            .mapToInt(x -> x)
            .toArray();
    }
}