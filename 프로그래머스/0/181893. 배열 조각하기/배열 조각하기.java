import java.util.*;

class Solution {
    public int[] solution(int[] arr, int[] query) {
        int st = 0;
        int en = arr.length - 1;
        
        for (int i = 0; i < query.length; i++) {
            if (i % 2 == 0) {
                en = st + query[i];
            }
            else {
                st += query[i];
            }
        }
        
        return Arrays.copyOfRange(arr, st, en + 1);
    }
}