class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        int n = asteroids.length;
        Stack<Integer> st = new Stack<>();
        for(int i=0; i<n; i++){
            int y = asteroids[i];
            if(st.isEmpty()){
                st.push(y);
            }else{
                if(st.peek()>0 && y<0){
                    while(!st.isEmpty() && st.peek()>0){
                        int x = st.peek();
                        if(Math.abs(x)<Math.abs(y)){
                            st.pop();
                        }else if(Math.abs(x)==Math.abs(y)){
                            st.pop();
                            y = 0;
                            break;
                        }else{
                            y = 0;
                            break;
                        }
                    }
                    if(y!=0){
                        st.push(y);
                    }
                }else{
                    st.push(y);
                }
            }
        }
        int arr[] = new int[st.size()];
        int i = st.size()-1;
        while(!st.isEmpty()){
            arr[i] = st.pop();
            i--;
        }
        return arr;
    }
}