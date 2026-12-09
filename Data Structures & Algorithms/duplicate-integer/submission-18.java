class Solution {
    public boolean hasDuplicate(int[] a) {
        HashMap<Integer,Integer> hash=new HashMap<>();
        for(int i=0;i<a.length;i++){
            if(hash.containsKey(a[i])){
                return true;
            }
            hash.put(a[i],i);
        }
        return false;
    }
}