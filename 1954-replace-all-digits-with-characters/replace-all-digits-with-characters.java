class Solution {
    public static Character shiftChar(char ch, int n){
        System.out.println(n);
        int k = ch;
        while(n>0){
            k++;
            n--;
        }
        return (char)k;
    }
    public String replaceDigits(String s) {
        StringBuffer sb = new StringBuffer();
        int n = s.length();
        for(int i=0; i<n; i+=2){
            char ch = s.charAt(i);
            sb.append(ch);
            if(i+1<n){
                int k = s.charAt(i+1)-'0';
                k = k%26;
                sb.append(shiftChar(ch,k));
            }
        }
        return sb.toString();
    }
}