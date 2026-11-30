import java.util.*;

class Solution {
    public int solution(int a, int b, int c, int d) {
        Map<Integer, Integer> map = new HashMap<>();
        
        map.merge(a, 1, Integer::sum);
        map.merge(b, 1, Integer::sum);
        map.merge(c, 1, Integer::sum);
        map.merge(d, 1, Integer::sum);
        
        if (map.size() == 4) {
            return Collections.min(map.keySet());
        }
        else if (map.size() == 3) {
            int answer = 1;
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                if (entry.getValue() == 1) {
                    answer *= entry.getKey();
                }
            }
            return answer;
        }
        else if (map.size() == 2) {
            boolean third = false;
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                if (entry.getValue() == 3) {
                    third = true;
                    break;
                }
            }
            
            if (third) {
                int answer = 0;
                for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                    if (entry.getValue() == 3) {
                        answer += entry.getKey() * 10;
                    }
                    else {
                        answer += entry.getKey();
                    }
                }
                
                return answer * answer;
            }
            else {
                Iterator<Integer> iter = map.keySet().iterator();
                int p = iter.next();
                int q = iter.next();
                
                return (p + q) * Math.abs(p - q);
            }
        }
        else {
            Iterator<Integer> iter = map.keySet().iterator();
            return iter.next() * 1111;
        }
    }
}