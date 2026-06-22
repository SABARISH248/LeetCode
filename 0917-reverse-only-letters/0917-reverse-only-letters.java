class Solution {
    public String reverseOnlyLetters(String s) {
        StringBuilder str = new StringBuilder(s);
        int l=0,r=s.length()-1;

        while(l<r){
            if(Character.isLetter(str.charAt(l)) && Character.isLetter(str.charAt(r))){
                char temp = str.charAt(l);
                str.setCharAt(l, str.charAt(r));
                str.setCharAt(r, temp);
                r--;l++;
            }
            else if(Character.isLetter(str.charAt(l))) r--;
            else l++;
        }
        return new String(str);
    }
}