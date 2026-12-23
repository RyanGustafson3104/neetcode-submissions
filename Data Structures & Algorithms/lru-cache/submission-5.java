class Node{
    int key = 0;
    int value = 0;

    Node prev = null;
    Node next = null;

    Node(int key, int value){
        this.key = key;
        this.value = value;
        this.prev = null;
        this.next = null;
    }
}

class LRUCache {
    int capacity = 1;
    HashMap<Integer, Node> map = new HashMap<>();
    Node left = new Node(0, 0);
    Node right = new Node(0, 0);

    public LRUCache(int capacity) {
        this.capacity = (capacity > 1) ? capacity : 1;

        map = new HashMap<Integer, Node>();

        left = new Node(0, 0);
        right = new Node(0, 0);

        left.next = right;
        right.prev = left;
    }

    private void insert(int key, int value){
        Node newNode = new Node(key, value);

        newNode.next = right;
        newNode.prev = right.prev;
        right.prev.next = newNode;
        right.prev = newNode;

        map.put(key, newNode);
    }

    private void remove(int key){
        Node temp = map.get(key);

        temp.prev.next = temp.next;
        temp.next.prev = temp.prev;

        map.remove(key);
    }
    
    public int get(int key) {
        if(map.containsKey(key)){
            Node temp = map.get(key);
            remove(key);
            insert(key, temp.value);
            return map.get(key).value;
        }

        return -1;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key))
            remove(key);
        
        insert(key, value);

        if(map.size() > capacity)
            remove(left.next.key);
    }
}
