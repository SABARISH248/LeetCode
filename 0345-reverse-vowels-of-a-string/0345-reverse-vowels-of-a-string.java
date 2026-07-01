class Solution {
    public boolean isVowel(char c) {
        return "aeiouAEIOU".indexOf(c) != -1;
    }

    public String reverseVowels(String s) {
        char[] str = s.toCharArray();

        int l = 0;
        int r = str.length - 1;

        while (l < r) {

            while (l < r && !isVowel(str[l])) {
                l++;
            }

            while (l < r && !isVowel(str[r])) {
                r--;
            }

            if (l < r) {
                char temp = str[l];
                str[l] = str[r];
                str[r] = temp;
                l++;
                r--;
            }
        }

        return new String(str);
    }
}