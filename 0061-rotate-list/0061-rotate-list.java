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

        if(head == null || head.next == null) return head;
        int len = 0;
        ListNode temp = head;
        while(temp != null) {
            len += 1;
            temp = temp.next;
        }
        
        k = k%len;

        int findNodeIndex = len - k;
        temp = head;
        int index = 0;

        while(temp != null && index != findNodeIndex) {
            index += 1;
            if(index == findNodeIndex) break;
            temp = temp.next;
        }

        ListNode nextNode = temp.next;
        temp.next = null;
        ListNode reverseFirstNode = reverseHead(nextNode);
        ListNode firstHead = head;
        ListNode reverseSecondNode = reverseHead(head);
        firstHead.next = reverseFirstNode;
        return reverseHead(reverseSecondNode);

    }

    public ListNode reverseHead(ListNode head) {

        ListNode prev = null;
        ListNode temp = head;

        while(temp != null) {
            ListNode nextNode = temp.next;
            temp.next = prev;
            prev = temp;
            temp = nextNode;
        }

        return prev;
    }
}