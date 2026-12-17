class Solution {
    public int[] replaceElements(int[] arr) {
       
        for(int i=0; i<arr.length; i++) {
            int greatest = 0;
            for(int j=i+1; j<arr.length; j++) {
                if(arr[j] > greatest) {
                    greatest = arr[j];
                }
            }
            if(greatest == 0) {
                arr[i] = -1;
            }else {
                arr[i] = greatest;
            }
            
        }
        return arr;
    }
}