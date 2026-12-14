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
    public ListNode mergeKLists(ListNode[] lists) {
        Queue<Integer> heap = new PriorityQueue<>();

        for(ListNode node : lists){

            while(node!=null){
                heap.add(node.val);
                node=node.next;
            }
        }
        ListNode dummy = new ListNode(0);
        ListNode merge = dummy;

        while(!heap.isEmpty()){
            merge.next = new ListNode(heap.remove());
            merge = merge.next;
        }
        return dummy.next;
    }
}