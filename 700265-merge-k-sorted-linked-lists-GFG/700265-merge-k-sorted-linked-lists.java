/* Linked List Node Structure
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
    public Node mergeKLists(Node arr[]) {
        // code here
        PriorityQueue<Node> pq= new PriorityQueue<>((a,b)-> a.data-b.data);
        
        //add all heads inside min heap for sorting 
        for(Node head :arr){
            if(head!=null){
                pq.add(head);
            }
        }
        
        Node dummy = new Node(0);
        
         Node temp=dummy;
        
        //
        while(!pq.isEmpty()){
        
       
        Node minNode=pq.poll();
        temp.next=minNode;
        
        temp=minNode;
        
        if(minNode.next!=null){
            pq.add(minNode.next);
        }
            
            
            
            
            
        }
        
        return dummy.next;
        
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna