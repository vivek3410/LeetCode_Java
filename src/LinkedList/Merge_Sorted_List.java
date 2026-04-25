package LinkedList;

public class Merge_Sorted_List {

    public static Node solution(Node l1,Node l2){
        Node head = new Node(-1);
        Node temp = head;

        while(l1 != null && l2 != null){
            if(l1.data < l2.data){
                temp.next = l1;
                l1 = l1.next;
            }else{
                temp.next = l2;
                l2 = l2.next;
            }
            temp = temp.next;
        }

        if(l1 != null){
            temp.next = l1;
        }

        if(l2 != null){
            temp.next = l2;
        }

        return head.next;
    }
    

    public static void main(String[] args) {
        List l1 = new List();
        List l2 = new List();

        l1.insert(1);
        l1.insert(3);
        l1.insert(6);

        l2.insert(2);
        l2.insert(4);
        l2.insert(5);
        l2.insert(8);

        Node res = solution(l1.head,l2.head);

        while(res != null){
            System.out.print(res.data + " ");
            res = res.next;
        }


    }
}
