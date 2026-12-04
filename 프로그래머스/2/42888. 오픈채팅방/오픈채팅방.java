import java.util.*;

class Solution {
    public String[] solution(String[] record) {
        String[] answer = {};
        
        List<String[]> list = new ArrayList<>();
        Map<String,String> map = new HashMap<>();
        for (int i=0; i<record.length; i++) {
            String[] s = record[i].split(" ");
            
            // Enter, Leave, Change 중 하나
            String command = s[0];
            String userId = s[1];
            String nickname;
            // uid 1234 Muzi
            // uid 4567 Prodo
            // Leave 1234
            // Enter 1234 prodo
            // change 4567 ryan
            
            // 출력을 확정지으면 안됨 -> 추후 닉네임이 변경되면 닉네임을 바꿔야함
            // id를 Map으로 관리?
            if(!command.equals("Leave")) {
                nickname = s[2];
                map.put(userId,nickname);
            }
            if (!command.equals("Change")) {
                list.add(new String[]{command, userId});
            }
        }
        answer = new String[list.size()];
        for (int i=0; i<list.size(); i++) {
            String command = list.get(i)[0];
            String userId = list.get(i)[1];
            String nickname = map.get(userId);
            if(command.equals("Enter")) {
                answer[i] = nickname+"님이 들어왔습니다.";
            }
            else {
                answer[i] = nickname+"님이 나갔습니다.";
            }
        }
        
        return answer;
    }
}