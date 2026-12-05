/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node bottom;

    Node(int x) {
        data = x;
        next = null;
        bottom = null;
    }
}*/

class Solution {
    public Node flatten(Node root) {
PriorityQueue<Node> Pq = new PriorityQueue<>((a,b)-> a.data-b.data);
   for(Node h =root ; h !=null ; h=h.next){
       Pq.add(h);
   }
   
   Node dummy= new Node(0);
   Node temp=dummy;
   
   while(!Pq.isEmpty()){
       Node minNode=Pq.poll();
       
       temp.bottom =minNode;
       temp=minNode;
       minNode.next=null;
       
       
       if(minNode.bottom!=null){
           Pq.add(minNode.bottom); ///so automatically minNode will be updated
       }
   }
return dummy.bottom;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna