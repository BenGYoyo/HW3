package il.ac.tau.cs.software1.collections;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.Collections;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	private record Pair(Character c, String s) {}

	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		// TODO: implement
		Map<Pair, Integer> counts = new HashMap<>();
		Map<Character, Integer> result = new HashMap<>();

	
		for (Map<Character, Set<String>> dict : mapsList) {
			for (Character c : dict.keySet()) {
				result.putIfAbsent(c, 0);
				for (String s : dict.get(c)) {
					Pair key = new Pair(c, s);
					counts.put(key, counts.getOrDefault(key, 0) + 1);
				}
			}
		}

		
		for (Pair key : counts.keySet()) {
			int count = counts.get(key);
			if (count > result.get(key.c())) {
				result.put(key.c(), count);
			}
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		// TODO: implement
		List<Integer> result = new ArrayList<>(lst);
		Collections.sort(result, (a, b) -> Double.compare(Math.cos(a % p), Math.cos(b % p)));
		return result;
	}
}
