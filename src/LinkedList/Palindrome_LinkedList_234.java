package LinkedList;

import java.util.ArrayList;
import java.util.Stack;

public class Palindrome_LinkedList_234 {

    public static boolean solution1(Node head){

        ArrayList<Integer> list = new ArrayList<>();

        Node curr = head;

        while(curr != null){
            list.add(curr.data);
            curr = curr.next;
        }

        int left = 0;
        int right = list.size() - 1;

        while(left < right){
            if(list.get(left) != list.get(right)){
                return false;
            }
            left++;
            right--;
        }

        return true;

    }

    public static boolean solution2(Node head){

        Stack<Integer> st = new Stack<>();

        Node curr = head;

        while(curr != null){
            st.push(curr.data);
            curr = curr.next;
        }

        curr = head;

        while(curr != null){
            if(curr.data != st.pop()){
                return false;
            }
            curr = curr.next;
        }

        return true;

    }
    

    public static void main(String[] args) {
        List list = new List();

        list.insert(1);
        list.insert(2);
        list.insert(2);
        list.insert(1);

        // System.out.println(solution1(list.head));
        System.out.println(solution2(list.head));

    }
}
