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
    public ListNode swapNodes(ListNode head, int k) {
      
      ListNode first=head;
      //phele wale ki postion find karo
       for(int i = 1; i<k;i++){
        first=first.next;
       } 

       //abhi length ki barri

       int len= 0;
       ListNode cur= head;
       while(cur!=null){
        len=len+1;
        cur=cur.next;
       }

       //abhi last me kth value;
       int pos= len-k+1;
       ListNode second=head;
       
       for(int i=1;i<pos;i++){
        second=second.next;

       }
       //ab swap karenge na bc ye hone chaiye
       int temp=first.val;
       first.val=second.val;
       second.val=temp;

       return head;

    }
}