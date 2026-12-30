class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer> mp = new LinkedHashMap<>();
        int countk=0;
        for(int i=0;i<arr.length;i++){
            mp.put(arr[i],mp.getOrDefault(arr[i],0)+1);
        }
        for(int i=0;i<arr.length;i++){
            if(mp.get(arr[i])==1) countk++;
            if(countk==k) return arr[i];
        }
        return "";
    }
}