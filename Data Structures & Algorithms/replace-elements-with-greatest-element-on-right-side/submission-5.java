class Solution {
    public int[] replaceElements(int[] arr) {
        int[] result=new int[arr.length];
        result[arr.length-1]=-1;
        int newmax=arr[arr.length-1];
        for(int i=arr.length-2;i>=0;i--){
            result[i]=newmax;
            newmax=Math.max(newmax,arr[i]);
        }
        return result;  
    }
}