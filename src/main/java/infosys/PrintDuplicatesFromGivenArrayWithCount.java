package infosys;

import java.util.HashMap;
import java.util.Map;

public class PrintDuplicatesFromGivenArrayWithCount {

	public static void main(String [] args) {
		int [] inputArray={1, 2, 3, 4, 2, 7, 8, 8, 3};
		Map<Integer,Integer> map= new HashMap<>();
		for(int num:inputArray) {
			map.put(num, map.getOrDefault(num, 0)+1);
		}
		for(Map.Entry<Integer,Integer> entry:map.entrySet())
		{
			if(entry.getValue()>1) {
				System.out.println(entry.getKey() + " -> " +entry.getValue());
			}
		}
	}
}
