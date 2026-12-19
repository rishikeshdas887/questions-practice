class twoStacks {
    int[] arr = new int[100];
    int size = 100;
    int top1, top2;

    twoStacks() {
        // Initialize the top pointers of both stacks
          this.top1=-1;
          this.top2=100;
        
    }

    void push1(int x) {
        // Insert the given element at the top of the first stack
      if(top1+1<top2){
          arr[++top1]=x;//increment first and then store the element 
      }
    }

    void push2(int x) {
        // Insert the given element at the top of the second stack
        if(top2-1>top1){
            arr[--top2]=x; //decrement first and then store the element 
        }
    }

    int pop1() {
        // Remove and return the top element of the first stack
        // Return -1 if the stack is empty
        if(top1==-1){ //if no element is there to move the 
            return -1;
        }
        
        int x=arr[top1]; // store the element to return after delete 
        top1--; //move the top1 pointer back side
        return x;
    }

    int pop2() {
        // Remove and return the top element of the second stack
        // Return -1 if the stack is empty
        if(top2==100){
            return -1;
        }
        int x=arr[top2];
        top2++;
        return x;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna