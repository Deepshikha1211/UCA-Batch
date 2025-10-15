package trees;

public class BST<Key extends Comparable<Key>, Value> {
  private Node root;

  private class Node {
    Key key;
    Value value;
    Node left;
    Node right;

    Node(Key key, Value value) {
      this.key = key;
      this.value = value;
    }
  }

  public Key min() {
   if(root == null) return null;
   return min(root).key;
  }

  private Node min(Node x) {
   if(x.left == null) return x;
   return min(x.left);
  }

  public Key max() {
   if(root == null) return null;
   return max(root).key;
  }

  private Node max(Node x) {
   if(x.right == null) return x;
   return max(x.right);
  }

  // Floor = largest key ≤ given key
  public Key floor(Key key) {
   Node x = floor(root, key);
   if(x == null) return null;
   return x.key;
  }

  private Node floor(Node x, Key key) {
   if(x == null) return null;

   int cmp = key.compareTo(x.key);
   if(cmp == 0) return x;
   if(cmp < 0) return floor(x.left, key);

   Node t = floor(x.right, key);
   if(t != null) return t;
   else return x;
  }

 // Ceil = smallest key ≥ given key
  public Key ceil(Key key) {
    Node x = ceil(root, key);
    if (x == null) return null;
    return x.key;
  }

  private Node ceil(Node x, Key key) {
    if (x == null) return null;

    int cmp = key.compareTo(x.key);
    if (cmp == 0) return x;
    if (cmp > 0) return ceil(x.right, key);

    Node t = ceil(x.left, key);
    if (t != null) return t;
    else return x;
  }

  // Rank = number of keys < given key
  public int rank(Key key) {
    return rank(root, key);
  }

  private int rank(Node x, Key key) {
    if (x == null) return 0;

    int cmp = key.compareTo(x.key);
    if (cmp < 0) return rank(x.left, key);
    else if (cmp > 0) return 1 + size(x.left) + rank(x.right, key);
    else return size(x.left);
  }

  private int size(Node x) {
    if (x == null) return 0;
    return 1 + size(x.left) + size(x.right);
  }
  
  
  public Value get(Key key) {
    return get(root, key);
  }

  private Value get(Node x, Key key) {
    if (x == null) return null;

    int cmp = key.compareTo(x.key);

    if (cmp == 0) return x.value;
    else if (cmp < 0) return get(x.left, key);
    else return get(x.right, key);
  }

  public void put(Key key, Value value) {
    root = put(root, key, value);
  }

  private Node put(Node x, Key key, Value value) {
    if (x == null) return new Node(key, value);

    int cmp = key.compareTo(x.key);

    if (cmp == 0) x.value = value;
    else if (cmp < 0) x.left = put(x.left, key, value);
    else x.right = put(x.right, key, value);

    return x; 
  }

  public static void main(String[] args) {
    BST<Integer, String> bst = new BST<>();

    bst.put(5, "A");
    bst.put(1, "X");
    bst.put(3, "Y");
    bst.put(4, "Z");
    bst.put(7, "B");

    assert bst.get(5).equals("A") : "Test failed for key 5";
    assert bst.get(1).equals("X") : "Test failed for key 1";
    assert bst.get(3).equals("Y") : "Test failed for key 3";
    assert bst.get(4).equals("Z") : "Test failed for key 4";
    assert bst.get(7).equals("B") : "Test failed for key 7";

    assert bst.min() == 1 : "Min failed";
    assert bst.max() == 7 : "Max failed";
    assert bst.floor(6) == 5 : "Floor failed";
    assert bst.ceil(6) == 7 : "Ceil failed";
    assert bst.rank(4) == 2 : "Rank failed";

    assert bst.get(10) == null : "Test failed for missing key 10";

    System.out.println("All BST tests passed successfully!");

  }  
}
