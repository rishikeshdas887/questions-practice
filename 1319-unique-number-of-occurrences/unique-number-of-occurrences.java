class Solution {
    public boolean uniqueOccurrences(int arr[]) {
        //edge case always 
        if(arr.length<0){
            return false;
        }
        HashMap<Integer,Integer> map=new HashMap();
         //first add all the numbers in the hashmap

         //increase the frequency of the numbers affter storing them 
         for(int num:arr){
            map.put(num,map.getOrDefault(num,0)+1);
         }
    //now check the uniqueness of the character 
        HashSet<Integer> set=new HashSet<>();

        for(int freq:map.values()){
  if(!set.add(freq)){
                return false;
            } //frequency exists then return false
        }
          
        return true;
          
        } 
        
    }


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna