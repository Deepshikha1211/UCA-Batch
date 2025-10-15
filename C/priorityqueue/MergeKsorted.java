package priorityqueue;

import java.util.PriorityQueue;

/**
 * Utility class to merge k sorted linked lists using a priority queue.
 */
public class MergeKsorted {

  /**
   * Definition for singly-linked list node.
   */
  static class ListNode {
    int val;
    ListNode next;

    ListNode(int x) {
      this.val = x;
      this.next = null;
    }
  }

  /**
   * Merges k sorted linked lists into one sorted list.
   *
   * @param lists an array of ListNode representing the heads of sorted linked lists
   * @return the head of the merged sorted linked list
   */
  public ListNode mergeKlists(ListNode[] lists) {
    PriorityQueue<ListNode> pq =
        new PriorityQueue<>((a, b) -> Integer.compare(a.val, b.val));

    for (ListNode node : lists) {
      if (node != null) {
        pq.offer(node);
      }
    }

    ListNode dummy = new ListNode(0);
    ListNode current = dummy;

    while (!pq.isEmpty()) {
      ListNode minNode = pq.poll();
      current.next = minNode;
      current = current.next;

      if (minNode.next != null) {
        pq.offer(minNode.next);
      }
    }
    return dummy.next;
  }

  /**
   * Main method to demonstrate merging of sorted linked lists.
   *
   * @param args command-line arguments
   */
  public static void main(String[] args) {
    // Create sample input: 3 sorted linked lists
    ListNode list1 = new ListNode(1);
    list1.next = new ListNode(4);
    list1.next.next = new ListNode(5);

    ListNode list2 = new ListNode(1);
    list2.next = new ListNode(3);
    list2.next.next = new ListNode(4);

    ListNode list3 = new ListNode(2);
    list3.next = new ListNode(6);

    ListNode[] lists = {list1, list2, list3};

    // Call merge function
    MergeKsorted solution = new MergeKsorted();
    ListNode mergedHead = solution.mergeKlists(lists);

    // Print result
    while (mergedHead != null) {
      System.out.print(mergedHead.val + " ");
      mergedHead = mergedHead.next;
    }
  }
}
