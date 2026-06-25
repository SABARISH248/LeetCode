class Solution {
    public double average(int[] s) {
        Arrays.sort(s);
        double sum=0;
        int n=s.length;
        for(int i=1;i<n-1;i++) sum+=s[i];
        return sum/(n-2);

    }
}