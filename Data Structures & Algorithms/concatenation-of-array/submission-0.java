class Solution {
    public int[] getConcatenation(int[] nums) {
        int n=nums.length;
        int arr[]=new int[2*n];

        for(int i=0;i<n;i++){
            int val=nums[i];
            arr[i]=val;
            arr[i+n]=val;
        }

        return arr;
    }
}