class Solution {
    public int solution(String s) {
        int answer = Integer.MAX_VALUE;
        
        int size = s.length();        
        
        for (int i=1; i<=size; i++) {
            StringBuilder sb = new StringBuilder();
            
            String prev = s.substring(0,i);
            int count = 1;
            int idx = i;
           
            while (idx + i <=s.length()) {
                String cur = s.substring(idx,idx+i);
                
                if(prev.equals(cur)) {
                    count++;
                }
                else {
                    if(count>1) sb.append(count);
                    sb.append(prev);
                    prev = cur;
                    count = 1;
                }
                idx += i;
            }
            if (count>1) sb.append(count);
            sb.append(prev);
            sb.append(s.substring(idx));
            answer = Math.min(answer, sb.length());
        }
        return answer;
    }
}