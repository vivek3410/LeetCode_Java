package LinkedList;

public class Remove_Duplicates_From_Sorted_List_83 {

    public static void solution(Node head){

        Node curr = head;

        while(curr != null && curr.next != null){
            if(curr.data == curr.next.data){
                curr.next = curr.next.next;
                return;
            }
        }
    }
    
    public static void main(String[] args) {
        List list = new List();

        list.insert(1);
        list.insert(1);
        list.insert(2);


        list.print();

        solution(list.head);

        list.print();
    }
}
