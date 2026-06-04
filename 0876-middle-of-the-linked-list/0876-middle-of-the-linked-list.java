/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 
 Normal method 1
class Solution {
    public ListNode middleNode(ListNode head) {
        ListNode temp= head;
        int c=0;
        while(temp!=null){
            temp=temp.next;
            c++;
        }
        int mid =c/2;
        temp=head;
        while(mid>0){
             temp=temp.next;
             mid--;
            }
        
        return temp;
    }
}
*/
//Slow pointer and fast Pointer

class Solution {
    public ListNode middleNode(ListNode head) {
        ListNode fast= head;
        ListNode slow=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
}