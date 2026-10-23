
import java.util.HashMap;

class LRUCache {

    class Node {
        int key, value;
        Node prev, next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    HashMap<Integer, Node> mp;
    Node head, tail;
    int cap;

    public LRUCache(int capacity) {
        this.cap = capacity;
        mp = new HashMap<>();

        head = new Node(-1, -1);
        tail = new Node(-1, -1);

        head.next = tail;
        tail.prev = head;
    }

    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void insert(Node node) {
        node.next = head.next;
        node.prev = head;

        head.next.prev = node;
        head.next = node;
    }

    public int get(int key) {
        if (!mp.containsKey(key)) {
            return -1;
        }

        Node curr = mp.get(key);

        remove(curr);
        insert(curr);

        return curr.value;
    }

    public void put(int key, int value) {
        if (mp.containsKey(key)) {
            Node curr = mp.get(key);
            curr.value = value;

            remove(curr);
            insert(curr);
            return;
        }

        if (mp.size() == cap) {
            Node lru = tail.prev;

            remove(lru);
            mp.remove(lru.key);
        }

        Node node = new Node(key, value);

        insert(node);
        mp.put(key, node);
    }
}
