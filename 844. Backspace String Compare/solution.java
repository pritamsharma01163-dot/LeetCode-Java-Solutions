/*class Solution {
    public boolean backspaceCompare(String s, String t) {
        char i='#';
        for(int j=0;j<t.length();j++){
            if(i==t.charAt(j)){
                return true;
            }
        }
        return false;
    }
}
*/
class Solution {
    public boolean backspaceCompare(String s,String t) {
        return build(s).equals(build(t));
    }
    private String build(String str){
        StringBuilder sb= new StringBuilder();
        for(int i=0;i<str.length();i++) {
            char c=str.charAt(i);
            if(c !='#'){
                sb.append(c);
            } else if(sb.length()>0){
                sb.deleteCharAt(sb.length()-1);
            }
        }
        return sb.toString();
    }
}