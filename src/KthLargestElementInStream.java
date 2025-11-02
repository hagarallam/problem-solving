import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class KthLargestElementInStream {

    PriorityQueue<Integer> queue2 = new PriorityQueue<>();

    int k;

    public KthLargestElementInStream(int k, int[] nums) {

        this.k = k;
        for (int num : nums) {
            if (queue2.size() < k) {
                queue2.add(num);
            } else if (num > queue2.peek()) {
                queue2.poll();
                queue2.add(num);
            }
        }
    }

    public int add(int val) {
        if (queue2.size() < k) {
            queue2.add(val);
        } else if (val > queue2.peek()) {
            queue2.poll();
            queue2.add(val);
        }
        return queue2.peek();
    }

    public static void main(String[] args) {
        KthLargestElementInStream stream = new KthLargestElementInStream(3, new int[]{4,2,8,5});
        System.out.println(stream.add(-3));
        System.out.println(stream.add(0));
        System.out.println(stream.add(2));
        System.out.println(stream.add(0));
        System.out.println(stream.add(4));
    }
}
