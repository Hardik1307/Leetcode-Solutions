class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st = new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(!st.isEmpty()&&st.peek()==ch) st.pop();
            else{
                st.push(ch);
            }
        }
        String ss = "";
        while(!st.isEmpty()){
            ss+=st.pop();
        }
        String fi ="";
        for(int i=ss.length()-1;i>=0;i--){
            fi+=ss.charAt(i);
        }
        return fi;
    }
}