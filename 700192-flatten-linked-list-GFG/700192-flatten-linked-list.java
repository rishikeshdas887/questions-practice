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
        // code here
        if (root==null || root.next ==null){
            return root;
        }
    
      root.next=flatten(root.next);
     
       return merge(root,root.next);
       
    }
    
    //the merge function 
    Node merge(Node list1, Node list2){
         Node newNode= new Node(0);
        Node temp=newNode;
        
       while(list1!=null && list2!=null){
       
        if(list1.data<list2.data){
            temp.bottom =list1;
            list1=list1.bottom;
            temp=temp.bottom;
        }
        else{
            temp.bottom =list2;
            list2=list2.bottom;
            temp=temp.bottom;
            
        }
       }
       
       if(list2!=null){
           temp.bottom =list2;
       }
       if(list1!=null){
           temp.bottom=list1;
       }
       
       return newNode.bottom;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna