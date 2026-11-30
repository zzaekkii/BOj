import java.util.*;

class Solution {
    
    record Job(int num, int duration, int requestAt) {}
    
    public int solution(int[][] jobs) {
        PriorityQueue<Job> pq = new PriorityQueue<>((a, b) -> {
            if (a.duration() != b.duration()) {
                return Integer.compare(a.duration(), b.duration());
            }
            if (a.requestAt() != b.requestAt()) {
                return Integer.compare(a.requestAt(), b.requestAt());
            }
            return Integer.compare(a.num(), b.num());
        });
        
        Job[] tasks = new Job[jobs.length];
        for (int i = 0; i < jobs.length; i++) {
            tasks[i] = new Job(i, jobs[i][1], jobs[i][0]);
        }
        Arrays.sort(tasks, (a, b) -> Integer.compare(a.requestAt(), b.requestAt()));
        
        
        int time = 0;
        int idx = 0;
        int answer = 0;
        while (idx < jobs.length || !pq.isEmpty()) {
            while (idx < jobs.length && tasks[idx].requestAt <= time) {
                pq.offer(tasks[idx++]);
            }
            
            if (pq.isEmpty()) {
                time = tasks[idx].requestAt();
                continue;
            }
            
            Job cur = pq.poll();
            time += cur.duration();
            
            answer += time - cur.requestAt();
        }
        
        return answer / jobs.length;
    }
}