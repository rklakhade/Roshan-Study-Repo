package practice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class P1 {

	public static void main(String[] args) {

		String[] swipes = {
			    "CARD_101,Amazon",
			    "CARD_202,Uber",
			    "CARD_101,Starbucks",
			    "CARD_303,Apple",
			    "CARD_202,Walmart"
			};
		
		///------------
//		HashSet<String> uniqueSet = new HashSet<>();
//		for (String str : swipes) {
//			String[] parts =str.split(",");
//			uniqueSet.add(parts[0]);
//		}
//		System.out.println(uniqueSet);
		///------------
		Map<String, List<String>> map = new HashMap<>();
		
		for (String string : swipes) {
			String[] parts =string.split(",");
			map.computeIfAbsent(parts[0], k->new ArrayList<>()).add(parts[1]);
		}
		System.out.println(map);
		
		map
		.entrySet()
		.stream()
		.filter(entry->entry.getValue().size()>=2)
		.forEach(entry-> System.out.println(entry.getKey() + " - "+ entry.getValue()));
				
				

	}

}
