import java.util.*;

class Solution {

    public void deleteMid(Stack<Integer> s) {

        int k = s.size() / 2;

        solve(s, k);
    }

    void solve(Stack<Integer> s, int k) {

        // Base condition
        if (k == 0) {
            s.pop();
            return;
        }

        // Temporarily remove top element
        int temp = s.pop();

        // Recursive call
        solve(s, k - 1);

        // Restore element
        s.push(temp);
    }
}