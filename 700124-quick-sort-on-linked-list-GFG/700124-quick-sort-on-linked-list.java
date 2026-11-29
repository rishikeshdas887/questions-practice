/* Structure of linked list Node
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
};*/
class Solution {
    
   public Node quickSort(Node head){

          if(head==null || head.next==null){
              return head;
          }

          Node tail=head;

          while(tail.next!=null){
              tail=tail.next;
          }

          sort(head,tail);

          return head;
      }

      //recursive quick sort
      private void sort(Node head, Node tail) {
          if(head==null || tail==null || head==tail || head==tail.next){
              return;
          }

          //partition the list
          Node pivot=partition(head,tail);

          //Sort left side 
          if(head!=pivot){
              Node prev=head;

              while(prev.next!=pivot){
                  prev=prev.next;
              }
              sort(head,prev);
          }

          //sort right side 
          if(pivot!=tail && pivot.next!=null){
              sort(pivot.next,tail);
          }
      }

      private Node partition(Node head, Node tail){
          Node pivot = head;
          Node boundary = head;
          Node curr = head.next;

          while (curr != tail.next) {
              if (curr.data < pivot.data) {
                  boundary = boundary.next;

                  int temp = boundary.data;
                  boundary.data = curr.data;
                  curr.data = temp;
              }
              curr = curr.next;
          }

          int temp = pivot.data;
          pivot.data = boundary.data;
          boundary.data = temp;

          return boundary;
        }
    
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna