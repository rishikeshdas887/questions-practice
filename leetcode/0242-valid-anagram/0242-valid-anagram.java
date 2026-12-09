class Solution {
    public boolean isAnagram(String s, String t) {
             int n1=s.length();
             int n2=t.length();
            if(n1!=n2){
                return false;
            }     

            //making  new array
            int count[]= new int[26];       


//increase first in the first  string 
            for(int i =0 ; i < n1 ; i++){
                count[s.charAt(i)-'a']++;

            }
//decrease the character in the second string to match the frequency or occurences
            for(int i =0 ; i <n2 ; i++){
                count[t.charAt(i)-'a']--;

            }
  // if character count is not zero for any character then character frequencies are different 
         for(int i =0 ; i<count.length ;i++){
              if(count[i]!=0)
{
   return false;
}            
         }
    return true;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna