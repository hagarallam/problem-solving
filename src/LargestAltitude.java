import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LargestAltitude {

    public static void main(String[] args) {
        int[] gain = new int[]{52,-91,72};
        System.out.println(largestAltitude(gain));
    }

    public static int largestAltitude(int[] gain) {
        //-5,1,5,0,-7
        //
        List<Integer> res = new ArrayList<>();
        res.add(0);
        res.add(gain[0]);
        for (int i = 1; i <gain.length; i++) {
            res.add(res.get(i)+gain[i]);
        }
        return Collections.max(res);
    }
}
