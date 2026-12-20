class Solution {
    public int compress(char[] chars) {
        int n=chars.length;
        int index=0;
        int i=0;

        while(i<n){
            char ch=chars[i];
            int count=0;

            while(i<n&& chars[i]==ch){
                count++;
                i++;
            }

            chars[index++]=ch;

            if(count>1){
                String str=String.valueOf(count);
                for(int j=0;j<str.length();j++){
                    chars[index++]=str.charAt(j);
                }
            }
        }
        return index;
    }
}