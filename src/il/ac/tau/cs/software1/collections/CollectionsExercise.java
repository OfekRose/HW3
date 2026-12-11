package il.ac.tau.cs.software1.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashMap;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Comparator;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> counts = new HashMap<>();

		for (Map<Character, Set<String>> dict : mapsList) {
			for (Map.Entry<Character, Set<String>> entry : dict.entrySet()) {
				Character c = entry.getKey();
				counts.putIfAbsent(c, new HashMap<>());
				Map<String, Integer> str_counts = counts.get(c);

				for (String s : entry.getValue()) {
					str_counts.put(s, str_counts.getOrDefault(s, 0) + 1);
				}
			}
		}

		Map<Character, Integer> result = new HashMap<>();
		for (Map.Entry<Character, Map<String, Integer>> entry : counts.entrySet()) {
			int max_count = 0;
			if (!entry.getValue().values().isEmpty()){
			max_count = Collections.max(entry.getValue().values());
			}
			result.put(entry.getKey(), max_count);
		}

		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	private static class WeirdComparator implements Comparator<Integer> {
		private int p;

		public WeirdComparator(int p) {
			this.p = p;
		}

		@Override
		public int compare(Integer a, Integer b) {
			return Double.compare(Math.cos(a % p), Math.cos(b % p));
		}
	}

	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<>(lst);
		Collections.sort(result, new WeirdComparator(p));
		return result;
	}
}
