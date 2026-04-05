//83. Remove Duplicates from Sorted List



public class removeDup {
    
}
class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode currNode = head;
        if(currNode==null)
        {
            return null;
        }
        while(currNode.next!=null)
        {
            if(currNode.val == currNode.next.val)
            {
                currNode.next = currNode.next.next;
            }else{
                currNode = currNode.next;
            }
        }
        return head;
    }
}