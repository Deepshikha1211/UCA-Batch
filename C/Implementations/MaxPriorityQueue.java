package Implementations;
/**
 * The MaxPriorityQueue class represents a priority
 * queue for integer data types. It supports
 * the usual insert and delete-the-maximum operations.
 * It also supports methods for checking the maximum,
 * checking if the priority queue is empty, and
 * getting the number of elements in the queue.
 */
public class MaxPriorityQueue {

  // Array to store heap elements (1-based indexing, pq[0] is unused)
  private int[] pq;

  // Number of elements currently in the queue
  private int size;

  /**
   * Constructor: Initializes an empty priority queue with given capacity.
   * @param capacity the maximum number of elements (approximate) this queue can hold
   */
  public MaxPriorityQueue(int capacity) {
    this.pq = new int[capacity + 1]; // +1 because we are using 1-based indexing
    this.size = 0; // initially, queue is empty
  }

  /**
   * Checks if the priority queue is empty.
   * @return true if queue has no elements, false otherwise
   */
  public boolean isEmpty() {
    return this.size == 0; // size == 0 means empty
  }

  /**
   * Returns the current number of elements in the queue.
   * @return size of the queue
   */
  public int size() {
    return this.size;
  }

  /**
   * Helper method: swaps elements at two positions in the array.
   * @param i first index
   * @param j second index
   */
  private void exch(int i, int j) {
    int temp = this.pq[i]; // store element at i in temp
    this.pq[i] = this.pq[j]; // move element at j to i
    this.pq[j] = temp; // put temp (original i) into position j
  }

  /**
   * Helper method: checks if element at index i is less than element at index j.
   * Used to compare priorities in the heap.
   * @param i first index
   * @param j second index
   * @return true if pq[i] < pq[j]
   */
  private boolean less(int i, int j) {
    return this.pq[i] < this.pq[j];
  }

  /**
   * Inserts a new element into the priority queue.
   * @param x the value to insert
   */
  public void insert(int x) {
    this.pq[++size] = x; // place new element at the end (increment size first)
    swim(size); // move the new element up to maintain heap order
  }

  /**
   * Moves an element at index k up the tree until heap order is restored.
   * This is called after insertion.
   * @param k the index of the element to move up
   */
  private void swim(int k) {
    // while not at root and parent is smaller
    while (k > 1 && less(k / 2, k)) {
      exch(k, k / 2); // swap with parent
      k = k / 2; // move up to parent's position
    }
  }

  /**
   * Removes and returns the maximum element (root) from the priority queue.
   * @return the maximum element
   */
  public int delMax() {
    int elem = this.pq[1]; // max element is at root (index 1)
    exch(1, size--); // swap root with last element and decrease size
    sink(1); // push the new root down to maintain heap order
    return elem; // return the original max
  }

  /**
   * Moves an element at index k down the tree until heap order is restored.
   * This is called after removing the max.
   * @param k the index of the element to move down
   */
  private void sink(int k) {
    while (2 * k <= size) { // while there is at least a left child
      int j = 2 * k; // left child index
      if (j < size && less(j, j + 1)) { // if right child exists and is larger than left
        j++; // use right child
      }
      if (!less(k, j)) { // if parent is not less than larger child, stop
        break;
      }
      exch(k, j); // swap with larger child
      k = j; // continue sinking down
    }
  }

  /**
   * Main method to test the priority queue.
   * @param args not used
   */
  public static void main(String[] args) {
    MaxPriorityQueue pq = new MaxPriorityQueue(32); // create queue with capacity 32

    // Insert elements
    pq.insert(2);
    pq.insert(7);
    pq.insert(4);
    pq.insert(5);
    pq.insert(3);
    pq.insert(3);
    pq.insert(2);
    pq.insert(9);

    // Remove and check max
    assert pq.delMax() == 9; // largest is 9

    // Insert another element
    pq.insert(8);

    // Test other operations
    assert pq.isEmpty() == false; // not empty
    assert pq.size() == 8; // 8 elements remaining

    // Remove elements in descending order
    assert pq.delMax() == 8;
    assert pq.delMax() == 7;
    assert pq.delMax() == 5;
    assert pq.delMax() == 4;
    assert pq.delMax() == 3;
    assert pq.delMax() == 3;
    assert pq.delMax() == 2;
    assert pq.delMax() == 2;
  }
}
