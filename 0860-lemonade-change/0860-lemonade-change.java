class Solution {
    public boolean lemonadeChange(int[] b) {
        int f=0,t=0,tw=0;
        for(int i:b){
            if(i==5){
                f++;
            }
            else if(i==10){
                if(f<=0){
                    return false;
                }
                else{
                    f--;
                    t++;
                }
            }
            else{
                if(f>0 && t>0){
                    f--;
                    t--;
                    tw++;
                }
                else if(f>=3){
                    f-=3;
                    tw++;
                }
                else{
                    return false;
                }
            }
        }
        return true;
    }
}
