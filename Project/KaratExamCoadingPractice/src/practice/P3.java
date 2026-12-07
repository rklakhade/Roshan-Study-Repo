package practice;

import java.util.HashMap;

public class P3 {
	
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
	
	public static void getOutgoingTotals(String[] logs) {

		HashMap<String, Integer> map = new HashMap<>();
		
		for (String string : logs) {
			String[] parts =string.split(",");
			if(!parts[1].equalsIgnoreCase("IN")) {
				map.put(parts[0], map.getOrDefault(parts[0], 0) + Integer.parseInt(parts[2]));
			}
			
		}
		System.out.println(map);
	}
	

}
