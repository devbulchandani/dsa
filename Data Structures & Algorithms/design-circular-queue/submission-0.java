class ListNode{
    int val;
    ListNode next;
    ListNode(int val){
        this.val = val;
    }
}
class MyCircularQueue {
    public int k;
    public ListNode head;
    public ListNode rear;

    public MyCircularQueue(int k) {
        this.k = k;
        this.head = new ListNode(0);
        this.rear = this.head;
    }
    
    public boolean enQueue(int value) {
        if (isFull()) return false;
        ListNode newNode = new ListNode(value);
        if (isEmpty()){
            this.head.next = newNode;
            this.rear = newNode;
        } else {
            this.rear.next = newNode;
            this.rear = newNode;
        }
        this.k--;
        return true;
    }
    
    public boolean deQueue() {
        if(isEmpty()) return false;
        this.head.next= this.head.next.next;
        if (this.head.next == null){
            this.rear = this.head;
        }
        this.k++;
        return true;
    }
    
    public int Front() {
        if(isEmpty()) return -1;
        return this.head.next.val;
    }
    
    public int Rear() {
        if (isEmpty()) return -1;
        return this.rear.val;
    }
    
    public boolean isEmpty() {
        return this.head.next == null;
    }
    
    public boolean isFull() {
        return this.k == 0;
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */