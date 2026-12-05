class Solution {
    public int solution(int n, int k) {
        int answer = 0;
        
        String str = calculate(n, k);
        
        String[] parts = str.split("0");
        
        for (String part : parts) {
            if(part.isEmpty()) continue;
            
            long num = Long.parseLong(part);
            if(isPrime(num)) answer++;
        }
        
        
        return answer;
    }
    
    public static String calculate(int n, int k) {
        StringBuilder sb = new StringBuilder();
        while (n!=0) {
            int num = n % k;
            n = n / k;
            sb.append(num);
        }
        return sb.reverse().toString();
    }
    public static boolean isPrime(long num) {
        if (num<2) return false;
        
        for (long i=2; i*i<=num; i++) {
            if (num % i ==0) return false;
        }
        return true;
    }
}