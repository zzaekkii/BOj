import java.util.*;

class Solution {
    record Truck(int weight, int exitTime) {}
    
    public int solution(int bridge_length, int weight, int[] truck_weights) {
        int time = 0;
        int totalWeight = 0;
        
        Queue<Truck> q = new ArrayDeque<>();
        
        for (int w : truck_weights) {
            time += 1;
            
            while (!q.isEmpty()
                   && (q.peek().exitTime() <= time
                    || q.size() == bridge_length
                    || totalWeight + w > weight)) {
                Truck first = q.poll();
                
                totalWeight -= first.weight;
                time = Math.max(time, first.exitTime());
            }
            
            q.offer(new Truck(w, time + bridge_length));
            totalWeight += w;
        }
        
        return time + bridge_length;
    }
}
