/* Structure of a doubly link list node
class Node {
    int data;
    Node prev, next;
    Node(int x) {
        data = x;
        prev = null;
        next = null;
    }
}*/

class Solution {
    public Node rotateDLL(Node head, int k) {
        // code here
    //edge cases 
    if(head==null || k==0 ){
        return head;
    }
    
    //start from the start 
    Node nthNode=head;
    for (int i =1 ;  i < k && nthNode!=null;i++){
        nthNode=nthNode.next;
    }
    
    //edge case if the list== n or list< n 
    
    if(nthNode==null || nthNode.next == null){
        return head;
    }
    
    //find the last node 
    Node temp=nthNode;
    while(temp.next!=null){
        temp=temp.next;
    }
    
    //new Head Bnao
    Node newHead=nthNode.next;
    
    
    //swap the links
    temp.next=head;
    head.prev=temp;
    nthNode.next=null;
    newHead.prev=null;
    
    return newHead;
    
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna