/* Structure of linked list node
class Node {

    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}
*/
class Solution {
    Node compute(Node head) {
        // code here
        //so now we have to use stack linked list , monotonic decreasing one  
        
        //edge case always 
        if(head==null || head.next ==null ){
            return head;
        }
        Stack<Node> st= new Stack<>();
        
        Node curr=head;
        
        
       //step 1: remove smaller nodes 
       while(curr!=null){
       while(!st.isEmpty() && st.peek().data < curr.data){
           st.pop();
       }
       
        st.push(curr); //move the current to top of the stack 
        curr=curr.next; // move current to point to next element 
        
       }
       
       
       //step 2: add the  survived nodes 
       
       Node newHead =st.get(0); //new head points to top of stack 
       Node temp=newHead;
       for(int i = 1 ; i < st.size() ; i++){
          temp.next=st.get(i);
          temp=temp.next;
          
       }
       
       temp.next=null;
       
       return newHead;
       
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna