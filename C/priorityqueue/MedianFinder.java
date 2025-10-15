package priorityqueue;

import java.util.ArrayList;
import java.util.List;

/**
 * A class that supports adding numbers and finding the median.
 */
public class MedianFinder {
  private List<Integer> list;

  /**
   * Constructor initializes the list.
   */
  public MedianFinder() {
    list = new ArrayList<>();
  }

  /**
   * Adds a number into the data structure.
   *
   * @param num the number to be added
   */
  public void addNum(int num) {
    int insertionPoint = findInsertionPoint(list, num);
    list.add(insertionPoint, num);
  }

  /**
   * Finds the insertion point for a target using binary search.
   *
   * @param list   the sorted list
   * @param target the number to insert
   * @return the index where the number should be inserted
   */
  private int findInsertionPoint(List<Integer> list, int target) {
    int start = 0;
    int end = list.size() - 1;

    if (list.isEmpty()) {
      return 0;
    }

    while (start <= end) {
      int mid = start + (end - start) / 2;
      int midVal = list.get(mid);

      if (midVal == target) {
        return mid;
      } else if (midVal < target) {
        start = mid + 1;
      } else {
        end = mid - 1;
      }
    }

    return start;
  }

  /**
   * Finds the median of all numbers added so far.
   *
   * @return the median value
   */
  public double findMedian() {
    int size = list.size();
    if (size == 0) {
      return 0.0;
    }

    if (size % 2 == 1) {
      return list.get(size / 2);
    } else {
      return (list.get(size / 2 - 1) + list.get(size / 2)) / 2.0;
    }
  }

  /**
   * Main method for testing the MedianFinder class.
   *
   * @param args command line arguments
   */
  public static void main(String[] args) {
    MedianFinder mf = new MedianFinder();
    mf.addNum(1);
    mf.addNum(2);
    System.out.println("Median: " + mf.findMedian()); // 1.5
    mf.addNum(3);
    System.out.println("Median: " + mf.findMedian()); // 2.0
  }
}
