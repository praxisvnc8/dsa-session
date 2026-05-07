// Program to find middle node efficiently using Slow-Fast Approach
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class LLfindMiddle {
    Node head;
    static Node LLfindMiddle(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    public void insertData(int data){
        Node newNode = new Node(data);

        if(head == null){
            head = newNode;
            return;
        }

        Node temp = head;

        while(temp.next!=null){
            temp = temp.next;
        }
        temp.next = newNode;
    }


    public static void main (String args[]){
        LLfindMiddle list = new LLfindMiddle();

        list.insertData(10);
         list.insertData(20);
          list.insertData(30);
           list.insertData(40);
            list.insertData(50);
             list.insertData(60);

        Node middle = LLfindMiddle(list.head);

        System.out.println("The data at the middle node is: "+ middle.data);
    }
}
