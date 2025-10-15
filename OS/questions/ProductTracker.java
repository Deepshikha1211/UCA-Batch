/*import java.util.*;

class ProductTracker {
    private HashMap<String, Integer> map;

    public ProductTracker() {
        map = new HashMap<>();
    }

    // Add product to wishlist
    public void wishlit(String productName) {
        map.put(productName, map.getOrDefault(productName, 0) + 1);
    }

    // Remove product (decrease count)
    public void delist(String productName) {
        if (!map.containsKey(productName)) return;

        int count = map.get(productName) - 1;
        if (count <= 0) {
            map.remove(productName);
        } else {
            map.put(productName, count);
        }
    }

    // Find product with maximum count
    public String getMaxProduct() {
        if (map.isEmpty()) return null;

        String maxProduct = null;
        int maxCount = Integer.MIN_VALUE;

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                maxProduct = entry.getKey();
            }
        }
        return maxProduct;
    }

    // Find product with minimum count
    public String getMinProduct() {
        if (map.isEmpty()) return null;

        String minProduct = null;
        int minCount = Integer.MAX_VALUE;

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() < minCount) {
                minCount = entry.getValue();
                minProduct = entry.getKey();
            }
        }
        return minProduct;
    }

    public static void main(String[] args) {
        ProductTracker pt = new ProductTracker();
        pt.wishlit("a");
        pt.wishlit("a");
        pt.wishlit("a");

        pt.wishlit("b");
        pt.wishlit("b");

        System.out.println(pt.getMaxProduct()); // a
        System.out.println(pt.getMinProduct()); // b

        pt.delist("a");
        pt.delist("a");
        System.out.println(pt.getMaxProduct()); // b
        System.out.println(pt.getMinProduct()); // a

        pt.delist("a");
        pt.delist("a");
        System.out.println(pt.getMaxProduct()); // b
        System.out.println(pt.getMinProduct()); // b
    }
} */


import java.util.*;

class ProductTracker {

    // ---------------------
    // Node definition: each node represents a frequency bucket
    // ---------------------
    class Node {
        int freq;                    // frequency of products in this bucket
        Set<String> products;        // all products with this frequency
        Node prev, next;             // doubly linked list pointers

        Node(int f) {
            freq = f;
            products = new HashSet<>();
        }
    }

    private Node head, tail;                   // head = min freq, tail = max freq
    private Map<String, Node> productToNode;   // product -> node (frequency bucket)

    public ProductTracker() {
        head = new Node(-1);  // dummy head
        tail = new Node(-1);  // dummy tail
        head.next = tail;
        tail.prev = head;

        productToNode = new HashMap<>();
    }

    // ---------------------
    // Helper: insert new node after given node
    // ---------------------
    private Node insertNodeAfter(Node prevNode, int freq) {
        Node newNode = new Node(freq);
        Node nextNode = prevNode.next;

        prevNode.next = newNode;
        newNode.prev = prevNode;

        newNode.next = nextNode;
        nextNode.prev = newNode;

        return newNode;
    }

    // ---------------------
    // Helper: remove node if its products set is empty
    // ---------------------
    private void removeNodeIfEmpty(Node node) {
        if (node != head && node != tail && node.products.isEmpty()) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }
    }

    // ---------------------
    // Add product (increment frequency)
    // ---------------------
    public void wishlit(String productName) {
        if (!productToNode.containsKey(productName)) {
            // new product → should go into freq=1 bucket
            Node first = head.next;
            if (first == tail || first.freq != 1) {
                first = insertNodeAfter(head, 1);  // create freq=1 bucket
            }
            first.products.add(productName);
            productToNode.put(productName, first);
        } else {
            // existing product → move to next bucket
            Node curr = productToNode.get(productName);
            int newFreq = curr.freq + 1;

            // check if next node has that freq
            Node nextNode = curr.next;
            if (nextNode == tail || nextNode.freq != newFreq) {
                nextNode = insertNodeAfter(curr, newFreq);
            }

            // move product
            curr.products.remove(productName);
            nextNode.products.add(productName);
            productToNode.put(productName, nextNode);

            // remove old bucket if empty
            removeNodeIfEmpty(curr);
        }
    }

    // ---------------------
    // Remove product (decrement frequency)
    // ---------------------
    public void delist(String productName) {
        if (!productToNode.containsKey(productName)) return;

        Node curr = productToNode.get(productName);
        int newFreq = curr.freq - 1;

        curr.products.remove(productName);
        if (newFreq == 0) {
            // product disappears completely
            productToNode.remove(productName);
        } else {
            // move to previous bucket
            Node prevNode = curr.prev;
            if (prevNode == head || prevNode.freq != newFreq) {
                prevNode = insertNodeAfter(curr.prev, newFreq);
            }
            prevNode.products.add(productName);
            productToNode.put(productName, prevNode);
        }

        // remove old bucket if empty
        removeNodeIfEmpty(curr);
    }

    // ---------------------
    // Get product with max frequency
    // ---------------------
    public String getMaxProduct() {
        if (tail.prev == head) return null; // no products
        return tail.prev.products.iterator().next(); // any one product
    }

    // ---------------------
    // Get product with min frequency
    // ---------------------
    public String getMinProduct() {
        if (head.next == tail) return null; // no products
        return head.next.products.iterator().next(); // any one product
    }

    // ---------------------
    // Test in main
    // ---------------------
    public static void main(String[] args) {
        ProductTracker pt = new ProductTracker();
        pt.wishlit("a");
        pt.wishlit("a");
        pt.wishlit("a");

        pt.wishlit("b");
        pt.wishlit("b");

        System.out.println(pt.getMaxProduct()); // a
        System.out.println(pt.getMinProduct()); // b

        pt.delist("a");
        pt.delist("a");
        System.out.println(pt.getMaxProduct()); // b
        System.out.println(pt.getMinProduct()); // a

        pt.delist("a");
        pt.delist("a");
        System.out.println(pt.getMaxProduct()); // b
        System.out.println(pt.getMinProduct()); // b
    }
}
