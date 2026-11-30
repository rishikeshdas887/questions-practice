/* Structure of Linked List Node
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}
*/

class Solution {
    Node deleteNode(Node head, int key) {
        // code here
        
        //edge case 1 
        if(head==null){
            return null;
        } // if no node is there 
        
        if(head.next==head && head.data==key)
        {
            return null;
        } //delete the node itself 
        
        
       // 2.Delete the head itself
       if(head.data==key){
       Node last=head;
       while(last.next!=head){
           last=last.next;
       }
       
       head=head.next;  //head will point to second element now 
       last.next=head; //last.next will also point to the second element 
       return head;
       }
        
        
        
        //3. Delete a position
       Node curr=head;
            while(curr.next!=head && curr.next.data!=key){
                curr=curr.next;
            }
        
        
    if(curr.next==head){
       return head;
    }
    
    curr.next=curr.next.next;  //the node will be deleted and curr.next will now point to the node placed after the deleted node 
    
    return head;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna