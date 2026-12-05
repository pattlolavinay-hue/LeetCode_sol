class Solution {
    public String resultingString(String s) {
        StringBuffer sb = new StringBuffer();
        Stack<Character> st = new Stack<>();
        for(int i=0; i<s.length(); i++){
            if(st.isEmpty()){
                st.push(s.charAt(i));
            }else{
                int a = st.peek();
                int b = s.charAt(i);
                if(a+1 == b || b+1 == a || Math.abs(a-b)==25){
                    st.pop();
                }else{
                    st.push(s.charAt(i));
                }
            }
        }
        while(!st.isEmpty()){
            sb.insert(0,st.pop());
        }
        return sb.toString();
    }
}