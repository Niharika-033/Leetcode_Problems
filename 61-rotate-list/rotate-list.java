/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || head.next==null || k==0){
            return head;
        }
        int n = 0;
        ListNode temp = head;
        while (temp != null) {
            n++;
            temp = temp.next;
        }
        k = k % n;
        int a=0;
        while(k!=a){
             ListNode temp1=head;
            while(temp1.next.next!=null){
                temp1=temp1.next;
            }
            ListNode last=temp1.next;
            temp1.next=null;
            last.next=head;
            head=last;
            a++;
         
        }
        return head;
    }
}