class Solution {
    public String solution(String code) {
        String ret = "";
        boolean mode = false;
        
        for (int idx = 0; idx < code.length(); idx++) {
            char c = code.charAt(idx);
            if (c == '1') {
                mode = !mode;
                continue;
            }
            
            if ((mode && idx % 2 == 1)
               || (!mode && idx % 2 == 0)) {
                ret += c;
            }
        }
        
        if (ret.isEmpty()) {
            return "EMPTY";
        }
        return ret;
    }
}