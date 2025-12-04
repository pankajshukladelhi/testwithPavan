/**Expected Output:
a=2, u=1, t=2, o=2, m=1, i=1, n=1

**/

package collectionFramwork;

import java.util.stream.Collectors;
import java.util.*;

public class Count_Occurrences_of_Each_Character {

	public static void main(String[] args) {
		String str = "automation";
		Map<Character, Long> countMap = str.chars()
		    .mapToObj(c -> (char) c)
		    .collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.counting()));
		System.out.println(countMap);

	}

}
