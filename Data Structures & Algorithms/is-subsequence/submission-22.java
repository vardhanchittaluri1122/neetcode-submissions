class Solution {
    public boolean isSubsequence(String s, String t) {
        int l=0,h=0;
        // if(s.length()==0){
        //     return true;
        // }
        for(h=0;h<t.length();h++){
            if(s.length()>l &&  s.charAt(l)==t.charAt(h)){
                l++;
            }
        }
        if(l==s.length()){
            return true;
        }else{
            return false;
        }
    }
}