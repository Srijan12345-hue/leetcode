
import java.util.HashMap;

class LFUCache {

    class Node {
        int key;
        int val;
        int freq;
        Node next;
        Node prev;

        Node(int key, int val) {
            this.key = key;
            this.val = val;
            this.freq = 1;
        }
    }

    class Dlinkedlist {
        Node head, tail;
        int size;

        Dlinkedlist() {
            head = new Node(-1, -1);
            tail = new Node(-1, -1);

            head.next = tail;
            tail.prev = head;
            size = 0;
        }

        void addfirst(Node node) {
            node.next = head.next;
            node.prev = head;

            head.next.prev = node;
            head.next = node;

            size++;
        }

        void remove(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
            size--;
        }

        Node removelast() {
            if (size == 0) {
                return null;
            }

            Node node = tail.prev;
            remove(node);
            return node;
        }
    }

    HashMap<Integer, Node> mp;
    HashMap<Integer, Dlinkedlist> freqmap;

    int cap;
    int minfreq;

    public LFUCache(int capacity) {
        cap = capacity;
        minfreq = 0;

        mp = new HashMap<>();
        freqmap = new HashMap<>();
    }

    private void updatefreq(Node node) {
        int ofreq = node.freq;

        Dlinkedlist olinkedlist = freqmap.get(ofreq);
        olinkedlist.remove(node);

        if (olinkedlist.size == 0 && minfreq == ofreq) {
            minfreq++;
        }

        node.freq++;

        Dlinkedlist nlist = freqmap.computeIfAbsent(
            node.freq, f -> new Dlinkedlist()
        );

        nlist.addfirst(node);
    }

    public int get(int key) {
        if (!mp.containsKey(key)) {
            return -1;
        }

        Node node = mp.get(key);
        updatefreq(node);

        return node.val;
    }

    public void put(int key, int value) {
        if (cap == 0) {
            return;
        }

        // Key already exists
        if (mp.containsKey(key)) {
            Node node = mp.get(key);
            node.val = value;

            updatefreq(node);
            return;
        }

        // Cache is full: remove the LFU node
        if (mp.size() == cap) {
            Dlinkedlist list = freqmap.get(minfreq);
            Node removed = list.removelast();

            mp.remove(removed.key);
        }

        // Insert new node with frequency 1
        Node node = new Node(key, value);

        Dlinkedlist list = freqmap.computeIfAbsent(
            1, f -> new Dlinkedlist()
        );

        list.addfirst(node);
        mp.put(key, node);

        minfreq = 1;
    }
}
