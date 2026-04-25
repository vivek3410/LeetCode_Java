package LinkedList;

public class Reverse_LinkedList_206 {

    public static Node solution(Node head){
        Node curr = head;
        Node prev = null;
        Node next = head;

        while(curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }
    
    public static void main(String[] args) {
        List list = new List();

        list.insert(1);
        list.insert(2);
        list.insert(3);
        list.insert(4);
        list.insert(5);

        list.print();
        Node rev = solution(list.head);

        while(rev != null){
            System.out.print(rev.data + " ");
            rev = rev.next;
        }
       
    }
}
