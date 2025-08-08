/*2.Given a number N, generate binary numbers from 1 to N using a queue.
Input:
N = 5
Output:
["1", "10", "11", "100", "101"] */

import java.util.LinkedList;
import java.util.Queue;

public class BinaryNumbers {
    public static void main(String[] args) {
        int n = 5;
        Queue<String> queue = new LinkedList<>();
        queue.add("1");

        while (n-- > 0) {
            String curr = queue.poll();
            System.out.println(curr);
            queue.add(curr + "0");
            queue.add(curr + "1");
        }
    }
    public static String[] generateBinaryNumbers(int n) {
        Queue<String> queue = new LinkedList<>();
        queue.add("1");
        String[] result = new String[n];

        for (int i = 0; i < n; i++) {
            String curr = queue.poll();
            result[i] = curr;
            queue.add(curr + "0");
            queue.add(curr + "1");
        }

        return result;
    }
}

