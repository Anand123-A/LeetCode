// 6 ms | 44.4 MB
class Solution {
    public int bagOfTokensScore(int[] tokens, int power) {
        Arrays.sort(tokens);

        int left = 0;
        int right = tokens.length - 1;
        int score = 0;
        int max_score = 0;

        while(left <= right){
            if(power >= tokens[left]){
                power  -= tokens[left];
                score += 1;
                left += 1;
                max_score = Math.max(max_score,score);
            }
            else if(score >= 1){
                power += tokens[right];
                right--;
                score--;
            }
            else{
                break;
            }
        }
        return max_score;
    }
}