 import java.util.HashSet;
    import java.util.Set;
    class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> seen =new HashSet<>();
        for (int num:nums){
            seen.add(num);
        }
        for(int num:seen){
            if(!seen.contains(reverse(num))){
                return num;  //if the number whose reversed is not present return the number 
            }
        }
            return -1;
        }

        private int reverse(int n ){
            int rev=0;
            while(n>0){
                rev=rev *10 +(n%10); //extracts the last number from a digit 
                n=n/10; //drops the last digit from the number so next iteration can take place 
            }
           return rev;
        }
     
    }


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna