class Solution {
    public List<Integer> spiralOrder(int[][] m) {
        int rs=0,re=m.length-1;
        int cs=0,ce=m[0].length-1;
        List<Integer> l= new ArrayList<>();
        while(rs<=re && cs<=ce){
            for(int i=cs;i<=ce;i++){
                l.add(m[rs][i]);
            }
            rs++;
            for(int i=rs;i<=re;i++){
                l.add(m[i][ce]);
            }
            ce--;
            if(rs<=re){
                for(int i=ce;i>=cs;i--){
                    l.add(m[re][i]);

                }
                re--;
            }
            if(cs<=ce){
                for(int i=re;i>=rs;i--){
                    l.add(m[i][cs]);
                }
                cs++;
            }
        }
        return l;
    }
}