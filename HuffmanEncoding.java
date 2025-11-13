import java.util.PriorityQueue;
import java.util.Comparator;

// Node class for Huffman tree
class HuffmanNode {
    int freq;
    char ch;
    HuffmanNode left, right;

    HuffmanNode(char ch, int freq) {
        this.ch = ch;
        this.freq = freq;
        left = right = null;
    }
}

public class HuffmanEncoding {

    // Function to print Huffman codes by traversing the tree
    public static void printCodes(HuffmanNode root, String code) {
        if (root == null)
            return;

        // If this is a leaf node → print the character and its code
        if (root.left == null && root.right == null) {
            System.out.println(root.ch + " : " + code);
            return;
        }

        printCodes(root.left, code + "0");
        printCodes(root.right, code + "1");
    }

    public static void buildHuffmanTree(char[] chars, int[] freq) {
        // Min-heap based on frequency
        PriorityQueue<HuffmanNode> pq = new PriorityQueue<>(new Comparator<HuffmanNode>() {
            public int compare(HuffmanNode a, HuffmanNode b) {
                return a.freq - b.freq;  // ascending order
            }
        });

        // Create leaf nodes and add to PQ
        for (int i = 0; i < chars.length; i++) {
            pq.add(new HuffmanNode(chars[i], freq[i]));
        }

        // Repeat until tree has only one node
        while (pq.size() > 1) {
            // Remove two nodes of lowest frequency
            HuffmanNode left = pq.poll();
            HuffmanNode right = pq.poll();

            // Create a new internal node with their combined frequency
            HuffmanNode parent = new HuffmanNode('-', left.freq + right.freq);
            parent.left = left;
            parent.right = right;

            // Add this node to PQ
            pq.add(parent);
        }

        // Root of Huffman tree
        HuffmanNode root = pq.poll();
        System.out.println("Huffman Codes:");
        printCodes(root, "");
    }

    public static void main(String[] args) {
        char[] chars = { 'A', 'B', 'C', 'D', 'E', 'F' };
        int[] freq  = { 5, 9, 12, 13, 16, 45 };

        buildHuffmanTree(chars, freq);
    }
}
