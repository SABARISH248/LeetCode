/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 
public class Solution {
    public int getLength(ListNode head){
        int len=0;
        ListNode temp=head;
         while(temp!=null){
            temp=temp.next;
            len++;
        }
        return len;
    }
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        int lenA=getLength(headA);
        int lenB=getLength(headB);
        int Diff=lenA-lenB;
        
        ListNode tempA= headA,tempB= headB;
        if(Diff>0){
            while(Diff>0){
                tempA=tempA.next;
                Diff--;
            }
        }
        else{
            while(Diff<0){
                tempB=tempB.next;
                Diff++;
            }
        }
        while(tempA!=tempB){
                tempA=tempA.next;
                tempB=tempB.next;
            }
            return tempA;
        
    }
}
*/
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode A=headA,B=headB;
        if(A==null|| B==null) return null;
        while(A!=B){
            A=(A==null)?headA:A.next;
            B=(B==null)?headB:B.next;
        } 
        return A;
    }
}