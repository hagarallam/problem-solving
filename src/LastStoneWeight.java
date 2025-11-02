import java.io.IOException;
import java.util.Comparator;
import java.util.PriorityQueue;

public class LastStoneWeight {

    public static void main(String[] args) throws IOException {
        int [] nums = new int[]{1,3};
        System.out.println(lastStoneWeight(nums));
    }

    public static int lastStoneWeight(int[] stones) {
        int res = 0 ;
        PriorityQueue<Integer> queue = new PriorityQueue<>(Comparator.reverseOrder());
        for(int stone : stones){
            queue.add(stone);
        }
        while(queue.size()>=2){
            int num1 = queue.poll();
            int num2 = queue.poll();
            if(num1!=num2){
                queue.add(num1-num2);
            }
        }
        if(queue.size()==1){
            res=queue.poll();
        }
        return res;
    }
}
