import java.util.*;
class Solution {
    static int[] dx = {0,0,1,-1};
    static int[] dy = {1,-1,0,0};
    public int solution(String dirs) {
        int answer = 0;
        
        int x = 0, y= 0;
        Set<String> set = new HashSet<>();
        
        for (int i=0; i<dirs.length(); i++) {
            String s = dirs.substring(i,i+1);
            int dir = direction(s);
            int nx =0, ny =0;
            nx = x + dx[dir];
            ny = y + dy[dir];
            if(nx<-5 || nx>5 || ny<-5 || ny>5) continue;
            
            String path1 = x+","+y+"->"+nx+","+ny;
            String path2 = nx + "," + ny + "->" + x + "," + y;
            
            set.add(path1);
            set.add(path2);
            
            x=nx;
            y=ny;
            
        }
        return set.size()/2;
        
    }
    public static int direction(String s) {
        if(s.equals("U"))
            return 0;
        else if(s.equals("D"))
            return 1;
        else if(s.equals("R"))
            return 2;
        else 
            return 3;
    }
}