/* Structure of a Linked List Node
class Node {
    int data;
    Node next;

    Node(int x){
        data = x;
        next = null;
    }
}*/

class Solution {
    Node divide(Node head) {
        // code here
        
        //1.edge case always 
        if(head==null || head.next==null){
            return head;
        }
        
        //2.make dummy nodes 
        Node evenDummy=new Node(-1);
        Node oddDummy = new Node(-1);
        
        Node evenTail=evenDummy;  //tail nodes basically tracks each node to easily attach next nodes 
        
        Node oddTail=oddDummy;
        
        Node curr=head;
       //1. step 1 : seperate the odd and even lists  
        while(curr!=null){
             Node nextNode=curr.next;
            curr.next=null;
            
            if(curr.data%2==0){
                evenTail.next=curr;
                evenTail=curr;
            } else{
                oddTail.next=curr;
                oddTail=curr;
                
            }
            curr=nextNode; //move the curr pointer in original list to next node 
            
            
        }
        
        //3. now connect the lists 
        
        evenTail.next=oddDummy.next; //connect the last node of even with the odd 
        
        if(evenDummy.next!=null){
            return evenDummy.next;
        }
        
     
            
               return oddDummy.next;
        
            
            
            
            
           }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna