class Solution {
    public long solution(int n, int[] times) {
        long st = 0;
        long en = Long.MAX_VALUE;
        
        while (st <= en) {
            long mid = (st + en) / 2;
            
            long cnt = 0;
            for (int t : times) {
                cnt += mid / t;
                
                if (cnt >= n) {
                    break;
                }
            }
            
            if (cnt >= n) {
                en = mid - 1;
            } else {
                st = mid + 1;
            }
        }
        
        return st;
    }
}