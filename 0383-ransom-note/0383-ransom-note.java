class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {

        //edge case always
        if(ransomNote.length()>magazine.length()){
            return false;
        }
        HashMap<Character,Integer> map =new HashMap<>();
          

          //making character arrays of both the strings to match the character count 
               char rN[]=ransomNote.toCharArray();
               char mZ[]=magazine.toCharArray();
             
             //increase frequency -> magazine is supply so increase it
   for(char ch:mZ){
    map.put(ch,map.getOrDefault(ch,0)+1);
   }




             //decrease frequency -> magazine is customer it is taking things
for(char ch:rN){
      map.put(ch,map.getOrDefault(ch,0)-1);
}

for(int count:map.values()){
    if(count<0 ){
        return false;
    }
}

return true;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna