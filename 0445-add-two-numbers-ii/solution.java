/*
 * Problem: Add Two Numbers II (LeetCode #445)
 * Difficulty: Medium
 * Language: Java
 * Runtime: 5 ms (Beats 38.15%)
 * Memory: 46.1 MB (Beats 42.37%)
 * Solved At: 2026-12-18 12:24:34 IST
 * Link: https://leetcode.com/problems/add-two-numbers-ii/
 */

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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
       Stack<Integer>st1=new Stack<>();
       Stack<Integer>st2=new Stack<>();
        
       while(l1!=null){
           st1.push(l1.val);
           l1=l1.next;
       } 
        
       while(l2!=null){
           st2.push(l2.val);
           l2=l2.next;
       } 
       
        int carry=0;
        ListNode head=null;
        
        while(!st1.isEmpty()||!st2.isEmpty()||carry>0){
            int sum=carry;
            
            if(!st1.isEmpty()){
                sum+=st1.pop();
            }
             if(!st2.isEmpty()){
                sum+=st2.pop();
            }
            
            carry=sum/10;
            
            ListNode node=new ListNode(sum%10);
            node.next=head;
            head=node;
        }
        return head;
        

    }
}