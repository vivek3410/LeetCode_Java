package LinkedList;

class Node {
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}

public class List {
    
    Node head;

    public void insert(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }

        Node curr = head;

        while(curr.next != null){
            curr = curr.next;
        }

        curr.next = newNode;
    }

    public void insertAtPos(int data,int pos){
        Node newNode = new Node(data);

        if(head == null){
            insert(data);
        }

        if(pos == 0){
            newNode.next = head.next;
            head = newNode;
            return;
        }

        Node curr = head;
        int count = 0;
        while(curr.next != null && count != pos - 1){
            curr = curr.next;
        }

        newNode.next = curr.next;
        curr.next = newNode;
    }

    public void print(){
        Node curr = head;

        while(curr != null){
            System.out.print(curr.data);
            if(curr.next != null){
                System.out.print(" -> ");
            }
            curr = curr.next;
        }

        System.out.println();
    }

}
