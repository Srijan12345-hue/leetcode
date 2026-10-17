
import java.util.Stack;

class MinStack {
    Stack<Long> st = new Stack<>();
    long mini;

    public MinStack() {
        mini = Long.MAX_VALUE;
    }

    public void push(int value) {
        long val = value;

        if (st.isEmpty()) {
            st.push(val);
            mini = val;
        } else if (val >= mini) {
            st.push(val);
        } else {
            st.push(2L * val - mini);
            mini = val;
        }
    }

    public void pop() {
        if (st.isEmpty()) {
            return;
        }

        long val = st.pop();

        if (val < mini) {
            mini = 2L * mini - val;
        }

        if (st.isEmpty()) {
            mini = Long.MAX_VALUE;
        }
    }

    public int top() {
        if (st.isEmpty()) {
            return -1;
        }

        long val = st.peek();

        if (val < mini) {
            return (int) mini;
        }

        return (int) val;
    }

    public int getMin() {
        if (st.isEmpty()) {
            return -1;
        }

        return (int) mini;
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */