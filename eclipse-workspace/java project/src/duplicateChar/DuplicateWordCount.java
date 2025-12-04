package duplicateChar;

import java.util.HashMap;
import java.util.Map;

public class DuplicateWordCount {

	public static void main(String[] args) {
		String text = "This is a sample text with some duplicate words. This text contains duplicate words.";

        // Split the text into words
        String[] words = text.split("\\s+");

        // Create a map to store word frequencies
        Map<String, Integer> wordCountMap = new HashMap<>();

        // Iterate through each word
        for (String word : words) {
            // Remove punctuation and convert to lowercase
            word = word.replaceAll("[^a-zA-Z]", "").toLowerCase();

            // Update the word count in the map
            wordCountMap.put(word, wordCountMap.getOrDefault(word, 0) + 1);
        }

        // Print duplicate words and their counts
        System.out.println("Duplicate words and their counts:");
        for (Map.Entry<String, Integer> entry : wordCountMap.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + " --> " + entry.getValue());
            }
        }
	
	 
	}
 
}

