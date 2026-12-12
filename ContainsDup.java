import java.util.HashMap;
import java.util.Map;

public class ContainsDup {
    public boolean containsDuplicate(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            int x = nums[i];
            if(map.containsKey(x)){
                return true;
            }
            else{
                map.put(x, i);
            }
        }
        return false;
    }
}
