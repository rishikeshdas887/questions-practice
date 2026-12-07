/* Node Structure
class Node {
    int data;
    Node next;
    Node(int key) {
        data = key;
        next = null;
    }
} 
*/
class Solution {
    int multiplyTwoLists(Node first, Node second) {
        // Code here
            long mod=1000000007;
            long  num1=0;
            long num2=0;
            
            //take the first number from list1 
            while(first!=null){
                num1 =(num1*10 +first.data)%mod;
                first=first.next;
            }
            
            
            //second number ko dhundho dusri list se 
            while(second!=null){
                num2=(num2*10 +second.data)%mod;
                second=second.next;
            }
            
            int  num= (int) ((num1*num2)%mod);
            return num ;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna