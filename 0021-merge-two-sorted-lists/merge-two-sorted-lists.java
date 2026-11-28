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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        //taking a dummy node to iterate through both lists
        ListNode dummy = new ListNode();
        ListNode curr = dummy;

        while(list1 != null && list2 != null){
            //comapring and adding in ll
            if(list1.val > list2.val){
                curr.next = list2;
                list2 = list2.next;
            }
            else{
                curr.next = list1;
                list1 = list1.next;
            }
            curr = curr.next;
        }

        //this is for checking which list became null and then linking the one which has some nodes left to the rest 
        curr.next = (list1 != null)?list1 :list2;

        return dummy.next;
    }
}
