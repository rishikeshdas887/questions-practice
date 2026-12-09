class Solution {
    public int[] intersection(int nums1[], int nums2[]) {
  
   HashSet<Integer> set = new HashSet<>();

     ArrayList<Integer> list = new ArrayList<>();
     //add the first array elements into loop  
    for (int num : nums1){
    set.add(num);
      
    }
     for(int num: nums2){
        if(set.remove(num)){
            list.add(num);
        }
       

     }
     //convert ArrayList to int[]
     int result[] = new int[list.size()];

     for(int i =0 ; i < list.size() ; i++){
       result[i]=list.get(i);
     }

    return result;
     
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna