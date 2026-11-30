import java.util.*;

class Solution {
    record Process(int idx, int priority) {}
    
    public int solution(int[] priorities, int location) {
        Queue<Process> q = new ArrayDeque<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        
        for (int i = 0; i < priorities.length; i++) {
            q.offer(new Process(i, priorities[i]));
            pq.offer(priorities[i]);
        }
        
        int answer = 1;
        while (!q.isEmpty()) {
            Process cur = q.poll();
            
            if (cur.priority() == pq.peek()) {
                pq.poll();
                if (cur.idx == location) {
                    return answer;
                }
                answer += 1;
            }
            else {
                q.offer(cur);
            }
        }
        
        return -1;
    }
}