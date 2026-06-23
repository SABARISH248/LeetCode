class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        char[] j = jewels.toCharArray();
        int sum=0;
        for(char c:j){
            
            int count = 0;
            for (int i = 0; i < stones.length(); i++) {
                if (stones.charAt(i) == c) {
                    count++;
                }
            }
            sum+=count;

        }
        return sum;
    }
}