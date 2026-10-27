
import java.util.*;

class MedianFinder {
    PriorityQueue<Integer> left;
    PriorityQueue<Integer> right;

    public MedianFinder() {
        // Max-heap: smaller half
        left = new PriorityQueue<>(Collections.reverseOrder());

        // Min-heap: larger half
        right = new PriorityQueue<>();
    }

    public void addNum(int num) {
        // Step 1: Add the number to the max-heap
        left.offer(num);

        // Step 2: Move the largest number from left to right
        right.offer(left.poll());

        // Step 3: Balance the sizes
        if (left.size() < right.size()) {
            left.offer(right.poll());
        }
    }

    public double findMedian() {
        // Odd number of elements
        if (left.size() > right.size()) {
            return left.peek();
        }

        // Even number of elements
        return ((double) left.peek() + right.peek()) / 2.0;
    }
}
