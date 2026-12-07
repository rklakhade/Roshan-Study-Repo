package practice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;

public class P4 {
	
	public static void main(String[] args) {
		
		String[] logs = {
				"ACC_101,IN,5000",
				"ACC_202,OUT,12000",
				"ACC_101,OUT,8000",
				"ACC_303,OUT,4000",
				"ACC_202,OUT,5000",
				"ACC_101,OUT,6000"
		};
		
		getOutgoingTotals(logs);
	}
	
	public static List<String> getOutgoingTotals(String[] logs) {

		HashMap<String, int[]> map = new HashMap<>();
		
		for (String string : logs) {
			String[] parts =string.split(",");
			if(!parts[1].equalsIgnoreCase("IN")) {
				int[] data =map.put(parts[0], map.computeIfAbsent(parts[0],k->new int[0]));
				data[0]+=Integer.parseInt(parts[2]);
				data[1]+=1;
			}
			
		}
		
		List<String> result = new ArrayList<>();
		for (Entry<String, int[]> entry : map.entrySet()) {
			String key = entry.getKey();
			int[] val = entry.getValue();
			
			if(val[0]>10000) {
				result.add(key + ":"+ val[0] + " : "+val[1]);
			}
			
		}
		
		Collections.sort(result);
		System.out.println(result);
		return result;
	}
	

}
