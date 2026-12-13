class Solution {
    public int sumOfUnique(int[] nums) {
      //edge case always
      if(nums.length==0){
    return 0 ; 
      }
        int sum =0;
     //count the frequency of each character ans store in hashmap
     HashMap<Integer, Integer> map=new HashMap<>();
     for(int num: nums ){
        map.put(num, map.getOrDefault(num,0)+1);
     }
     //now add the unique character together not only frequecny count 
     for(Map.Entry<Integer,Integer>entry:map.entrySet()){
       int num=entry.getKey(); //store the key
       int  freq=entry.getValue(); //store the value's freq

   if(freq==1){
    sum=sum+num;
   }

     }
        
        return sum;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna