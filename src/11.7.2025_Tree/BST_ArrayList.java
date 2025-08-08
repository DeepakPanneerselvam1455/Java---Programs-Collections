import java.util.ArrayList;
import java.util.Collections;
public class BST_ArrayList {
    private ArrayList<Integer> bstList;

    public BST_ArrayList() {
        bstList = new ArrayList<>();
    }

    // Insert a key and keep list sorted (BST property)
    public boolean insert(int key) {
        if (bstList.contains(key)) return false;
        bstList.add(key);
        Collections.sort(bstList);
        return true;
    }

    // In-order traversal (returns sorted list)
    public ArrayList<Integer> inorder() {
        return new ArrayList<>(bstList);
    }

    // Pre-order traversal (simulate for BST)
    public ArrayList<Integer> preorder() {
        ArrayList<Integer> result = new ArrayList<>();
        preorderRec(0, bstList.size() - 1, result);
        return result;
    }

    private void preorderRec(int start, int end, ArrayList<Integer> result) {
        if (start > end) return;
        int mid = (start + end) / 2;
        result.add(bstList.get(mid));
        preorderRec(start, mid - 1, result);
        preorderRec(mid + 1, end, result);
    }

    // Post-order traversal (simulate for BST)
    public ArrayList<Integer> postorder() {
        ArrayList<Integer> result = new ArrayList<>();
        postorderRec(0, bstList.size() - 1, result);
        return result;
    }

    private void postorderRec(int start, int end, ArrayList<Integer> result) {
        if (start > end) return;
        int mid = (start + end) / 2;
        postorderRec(start, mid - 1, result);
        postorderRec(mid + 1, end, result);
        result.add(bstList.get(mid));
    }

    // Search for a key
    public boolean search(int key) {
        return bstList.contains(key);
    }

    // Delete a key
    public boolean delete(int key) {
        return bstList.remove((Integer) key);
    }

    // Get size of BST
    public int getSize() {
        return bstList.size();
    }

    // Get height of BST (simulate balanced BST)
    public int getHeight() {
        return getHeightRec(0, bstList.size() - 1);
    }

    private int getHeightRec(int start, int end) {
        if (start > end) return 0;
        int mid = (start + end) / 2;
        int leftHeight = getHeightRec(start, mid - 1);
        int rightHeight = getHeightRec(mid + 1, end);
        return Math.max(leftHeight, rightHeight) + 1;
    }

    // Check if the list is a valid BST (sorted, no duplicates)
    public boolean isBST() {
        for (int i = 1; i < bstList.size(); i++) {
            if (bstList.get(i - 1) >= bstList.get(i)) return false;
        }
        return true;
    }

    // Main method to test BST_ArrayList operations
    public static void main(String[] args) {
        BST_ArrayList tree = new BST_ArrayList();
        tree.insert(50);
        tree.insert(30);
        tree.insert(20);
        tree.insert(40);
        tree.insert(70);
        tree.insert(60);
        tree.insert(80);

        System.out.println("In-order: " + tree.inorder());
        System.out.println("Pre-order: " + tree.preorder());
        System.out.println("Post-order: " + tree.postorder());
        System.out.println("Is BST: " + tree.isBST());
        System.out.println("Size: " + tree.getSize());
        System.out.println("Height: " + tree.getHeight());

        int keyToSearch = 40;
        System.out.println("Is key " + keyToSearch + " present? " + tree.search(keyToSearch));

        tree.delete(20);
        System.out.println("In-order after deleting 20: " + tree.inorder());
        tree.delete(30);
        System.out.println("In-order after deleting 30: " + tree.inorder());
        tree.delete(50);
        System.out.println("In-order after deleting 50: " + tree.inorder());
    }
}
