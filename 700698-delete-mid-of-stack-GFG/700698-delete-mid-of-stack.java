class Solution {
    public void deleteMid(Stack<Integer> s) {
        // code here
        int k =s.size()/2; // find middle of the stack 
        solve(s,k); // call the recursive function to do the operation 
    }
    
    void solve(Stack<Integer> s, int k ){
        
        //delete middle of the stakc when found 
        if(k==0){
            s.pop(); //delete kro 
            return ;
        }
        
        int temp=s.pop();
        //recursive call , means same method ko dobara call kro par 1 decrease kar ke 
        solve(s,k-1);
        
        s.push(temp);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna