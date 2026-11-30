import java.util.*;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        List<Integer> answer = new ArrayList<>();
        
        int days = 0;
        for (int i = 0; i < progresses.length; i++) {
            int left = 100 - progresses[i];
            days += ((left + (speeds[i] - 1)) - days * speeds[i]) / speeds[i];
            
            int cnt = 1;
            for (int j = i + 1; j < progresses.length; j++) {
                int leftNext = 100 - progresses[j];
                
                if (leftNext <= speeds[j] * days) {
                    i += 1;
                    cnt += 1;
                }
                else {
                    break;
                }
            }
            answer.add(cnt);
        }
        
        return answer.stream()
            .mapToInt(x -> x)
            .toArray();
    }
}