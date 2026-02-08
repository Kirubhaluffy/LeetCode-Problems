import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;

public class Topk {

    public String[] Topkelement(String[] strs, int k) {

        // Step 1: Frequency map
        Map<String, Integer> map = new HashMap<>();
        for (String s : strs) {
            map.put(s, map.getOrDefault(s, 0) + 1);
        }

        // Step 2: Bucket
        ArrayList<String>[] bucket = new ArrayList[strs.length + 1];
        for (int i = 0; i < bucket.length; i++) {
            bucket[i] = new ArrayList<>();
        }

        // Step 3: Fill bucket
        for (String key : map.keySet()) {
            int freq = map.get(key);
            bucket[freq].add(key);
        }

        // Step 4: Collect result
        String[] result = new String[k];
        int idx = 0;

        for (int i = bucket.length - 1; i >= 0 && idx < k; i--) {
            for (String val : bucket[i]) {
                result[idx++] = val;
                if (idx == k) break;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Topk obj = new Topk();
        String[] strs = {"banana","apple","apple","banana","apple"};

        String[] ans = obj.Topkelement(strs, 2);

        for (String s : ans) {
            System.out.println(s);
        }
    }
}
