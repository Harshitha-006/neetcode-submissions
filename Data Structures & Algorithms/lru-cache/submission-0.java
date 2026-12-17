class LRUCache {
    class Node {
        int key;
        int value;
        Node next;
        Node prev;
        Node(int key,int value) {
            this.key=key;
            this.value=value;
        }
    }
    HashMap<Integer,Node> map;
    int capacity;
    Node head,tail;

    public LRUCache(int capacity) {
        this.capacity=capacity;
        map=new HashMap<>();
        head=new Node(0,0);
        tail=new Node(0,0);
        head.next=tail;
        tail.prev=head;
    }

    void remove(Node node) {
        node.prev.next=node.next;
        node.next.prev=node.prev;
    }

    void insert(Node node) {
        Node prevNode=tail.prev;
        tail.prev=node;
        prevNode.next=node;
        node.prev=prevNode;
        node.next=tail;

    }
    
    public int get(int key) {
        if(!map.containsKey(key)) return -1;
        Node node=map.get(key);
        remove(node);
        insert(node);
        return node.value;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)) {
            Node old=map.get(key);
            remove(old);
        }
        Node node=new Node(key,value);
        map.put(key,node);
        insert(node);
        if(map.size()>capacity) {
            Node lru=head.next;
            remove(lru);
            map.remove(lru.key);
        }
    }
}
