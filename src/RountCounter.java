import java.util.PriorityQueue;
import java.util.Queue;

class RecentCounter {

    public static void main(String[] args) {
        RecentCounter obj = new RecentCounter();
        int param_1 = obj.ping(1);
        int param_2 = obj.ping(100);
        int param_3 = obj.ping(3001);
        int param_4 = obj.ping(3002);

    }
    Queue<Integer> pings = new PriorityQueue<>();
    public RecentCounter() {

    }
    public int ping(int t) {
        // 1       =
        // 100     =
        // 3001
        // 3002
        pings.add(t);
        while(t-3000>pings.peek()){

            pings.poll();
        }
        return pings.size();
    }

}