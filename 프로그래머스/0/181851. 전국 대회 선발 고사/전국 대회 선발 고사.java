import java.util.*;

class Solution {
    public int solution(int[] rank, boolean[] attendance) {
        List<Integer> students = new ArrayList<>();
        
        for (int i = 0; i < rank.length; i++) {
            if (!attendance[i]) {
                continue;
            }
            
            students.add(i);
        }
        
        students.sort((a, b) -> Integer.compare(rank[a], rank[b]));
        
        return 10000 * students.get(0)
            + 100 * students.get(1)
            + students.get(2);
    }
}