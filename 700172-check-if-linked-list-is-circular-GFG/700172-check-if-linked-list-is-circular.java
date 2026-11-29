/* Linked List Node Structure
class Node
{
    int data;
    Node next;
    Node(int d)
    {
        data = d;
        next = null;
    }
}
*/

class Solution {
    boolean isCircular(Node head) {
        // code here
        if(head==null){
            return true; //empty list counters as circular in linked list 
        }
        
        Node temp=head.next;
        while(temp!=null && temp!=head){
            temp=temp.next;
        }
        
        return temp==head;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna