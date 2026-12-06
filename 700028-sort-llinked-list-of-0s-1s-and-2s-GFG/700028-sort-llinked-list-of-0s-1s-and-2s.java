/*
class Node {
    int data;
    Node next;

    Node(int d)
    {
        data = d;
        next = null;
    }
}*/

class Solution {
    public Node segregate(Node head) {
        // code here
      //edge case always 
      if(head==null || head.next==null){
          return head;
      }
      
      //now make 3 dummy nodes to start with fro 3 lists seperately 
      Node oneD= new Node(0) ;
      Node twoD= new Node(0);
      Node zeroD=new Node(0);
      
      Node zero =zeroD;
      Node one = oneD;
      Node two =twoD;
      
      Node curr=head; //declare current 
      while(curr!=null){
          if(curr.data==0){
              zero.next=curr;
              zero =zero.next;
              
          }else if (curr.data==1){
              one.next=curr;
              one=one.next;
              
          } else{
              two.next=curr;
              two=two.next;
          }
          curr=curr.next;
          
      }
      
      two.next=null;
      one.next=twoD.next;
      zero.next=oneD.next;
      return zeroD.next;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna