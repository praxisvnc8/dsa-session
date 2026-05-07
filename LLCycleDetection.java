// Program to check if there exists a cycle in a linkedlist
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class LLCycleDetection {
    Node head;
    public static boolean hasCycle(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast){
                return true;
            }
        }
        return false;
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
        LLCycleDetection list = new LLCycleDetection();

        list.insertData(10);
        list.insertData(20);
        list.insertData(30);
        list.insertData(40);
        list.insertData(50);
        list.insertData(60);

        // Manually creating a cycle
        // list.head.next.next.next.next = list.head.next;

        if (hasCycle(list.head)) {
            System.out.println("Cycle detected in the Linked List!");
        } else {
            System.out.println("No cycle found.");
        }
    }
}
