import java.util.*;
import java.util.stream.*;
class Solution {
    private final static int MEMO_LENGTH = 10;
    
    public String solution(String X, String Y) {
        int[] memoX = new int[MEMO_LENGTH];
        int[] memoY = new int[MEMO_LENGTH];
        
        setMemo(memoX, X);
        setMemo(memoY, Y);
        
        StringBuilder sb = new StringBuilder();
        IntStream.range(0, MEMO_LENGTH)
                 .forEach(index -> {
                    int targetIndex = MEMO_LENGTH - index -1;
                    int min = Math.min(memoX[targetIndex],memoY[targetIndex]);
                    
                    if(min == 0){
                        return;
                    }
                    
                    sb.append(Integer.toString(targetIndex).repeat(min));
                 });
        
        
        return validateNumber(sb);
    }
    
    private void setMemo(int[] memo, String target){
        for(char curr: target.toCharArray()){
            memo[curr - '0']+=1;
        }
    }
    
    private String validateNumber(StringBuilder sb){
        if(sb.isEmpty()){
            return "-1";
        }
        
        if(sb.charAt(0) == 48){
            return "0";
        }
        
        return sb.toString();
    }
}