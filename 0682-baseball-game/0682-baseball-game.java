class Solution {
    public int calPoints(String[] o) {
        Stack<Integer> s =new Stack<>();
        for(int i=0;i<o.length;i++){
            if(o[i].equals("C")) s.pop();
            else if(o[i].equals("D")) s.push(s.peek()*2);
            else if(o[i].equals("+")){
                int x= s.pop();
                int y= s.pop();
                s.push(y);
                s.push(x);
                s.push(x+y);
            }
            else s.push(Integer.parseInt(o[i]));
        }
        int sum=0;
        while(!s.isEmpty()){
            sum+=s.pop();
        }
        return sum;
    }
}