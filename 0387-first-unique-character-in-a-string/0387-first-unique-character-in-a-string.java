class Solution {
    public int firstUniqChar(String s) {
      HashMap<Character , Integer> map = new HashMap<>();
  char es[]=s.toCharArray();//1. Character array making 

//2.loop through the char array and retrieve / get the frequency
for(char ch:es){
    map.put(ch,map.getOrDefault(ch,0)+1);
}


//looping through each character in es to get index of the chracter with freq ==1

for(int i =0 ; i<es.length; i++){
    if(map.get(es[i])==1){
   return i;

    }
}



      


return -1;





    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna