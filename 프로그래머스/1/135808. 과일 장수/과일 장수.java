import java.util.*;
import java.util.stream.*;
class Solution {
    private static int answer = 0;
    
    public int solution(int k, int m, int[] score) {
        int[] memo = new int[k+1];
        setMemo(memo, score);
        
        int acc = 0;
        for (int i = memo.length - 1; i >= 0; i--) {
            acc += memo[i];
            int quotient = acc / m;
    
            if (quotient >= 1) {
                answer += quotient * i * m;
                acc = acc % m;
            }
        }
        
        return answer;
    }
    
    private void setMemo(int[] memo, int[] score){
        for(int element: score){
            memo[element]+=1;
        }
    }
}