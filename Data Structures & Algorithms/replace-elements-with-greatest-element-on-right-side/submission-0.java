class Solution {
    public int[] replaceElements(int[] arr) {
        int maxi=0; int temp=0;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
               temp=arr[j];
               maxi=Math.max(temp,maxi);
            }
            arr[i]=maxi;
            maxi=0;
        }
        arr[arr.length-1]=-1;
        return arr;
    }
}