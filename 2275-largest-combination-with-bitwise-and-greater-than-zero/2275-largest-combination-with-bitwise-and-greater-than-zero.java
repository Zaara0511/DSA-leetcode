class Solution {
    public int largestCombination(int[] candidates) {
        int n=candidates.length;
        int ans=0;
        for(int i=0;i<32;i++){
            int c=0;
            for(int ca: candidates){
                if((ca & (1<<i))!=0)
                {
                    c++;
                }
            }
            ans=Math.max(ans,c);
        }
        return ans;
    }
}