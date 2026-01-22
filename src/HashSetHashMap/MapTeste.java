package HashSetHashMap;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class MapTeste {

	public static void main(String[] args) {
		

		
		Integer[] nums = new Integer[4];
		nums[0] = 11;
		nums[1] = 15;
		nums[2] = 2;
		nums[3] = 7;
		
		twoSum(nums, 9);

		
	}
	
	public static void twoSum(Integer[] nums, int target) {
	    Map<Integer, Integer> map = new TreeMap<>();

	    for (int i = 0; i < nums.length; i++) {
	        int complemento = target - nums[i];

	        if (map.containsKey(complemento)) {
	            System.out.println(nums[map.get(complemento)] + ", " + nums[i]);
	            return;
	        }

	        map.put(nums[i], i);
	    }
	}


}
	