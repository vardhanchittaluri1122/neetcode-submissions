class Solution {
    public String addSpaces(String s, int[] spaces) {
        int l=0;
        int length=s.length();
        StringBuilder str=new StringBuilder();
        for(int i=0;i<length;i++){
            if(l<spaces.length && i==spaces[l]){
                str.append(" ");
                l++;
            }
            str.append(s.charAt(i));
        }
        return str.toString();
    }
}
