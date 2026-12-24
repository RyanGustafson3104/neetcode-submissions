class MinStack {
    public class Node{
        int val = 0;
        int min = 0;

        public Node(int val, int min){
            this.val = val;
            this.min = min;
        }
    }
    ArrayDeque<Node> stack = new ArrayDeque<>();
    public MinStack() {
        stack = new ArrayDeque<>();
    }
    
    public void push(int val) {
        if(stack.isEmpty())
            stack.push(new Node(val, val));
        else
            stack.push(new Node(val, Math.min(val, stack.peek().min)));
    }
    
    public void pop() {
        stack.pop();
    }
    
    public int top() {
        return stack.peek().val;
    }
    
    public int getMin() {
        return stack.peek().min;
    }
}
