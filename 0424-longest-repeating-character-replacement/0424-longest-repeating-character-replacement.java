class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq=new int[26];
        int l=0,maxi=0,Maxfreq=0;
        for(int r=0;r<s.length();r++){
            freq[s.charAt(r)-'A']++;
            Maxfreq=Math.max(Maxfreq,freq[s.charAt(r)-'A']);
            while((r-l+1)-Maxfreq>k){
                freq[s.charAt(l)-'A']--;
                l++;
            }
            maxi=Math.max(maxi,(r-l+1));
        }
        return maxi;
    }
}