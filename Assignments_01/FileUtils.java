import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class FileUtils {

    /**
     * Reads a file, counts the frequency of each word (case-insensitive, ignoring punctuation),
     * and handles IO exceptions gracefully.
     * 
     * @param filePath The path of the file to read.
     * @return A map containing words as keys and their frequencies as values. Returns an empty map on error.
     */
    public static Map<String, Integer> countWordFrequency(String filePath) {
        Map<String, Integer> wordCountMap = new HashMap<>();

        // Using try-with-resources to automatically close the BufferedReader
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            
            // Read the file line by line
            while ((line = reader.readLine()) != null) {
                // Make the string lower-case and replace all punctuation with a space, then split by whitespace
                String[] words = line.toLowerCase().replaceAll("[^a-z0-9\\s]", " ").split("\\s+");
                
                for (String word : words) {
                    if (!word.trim().isEmpty()) {
                        // Count the frequency of each word
                        wordCountMap.put(word, wordCountMap.getOrDefault(word, 0) + 1);
                    }
                }
            }
        } catch (FileNotFoundException e) {
            // Handle FileNotFoundException
            System.err.println("Error: The file at path '" + filePath + "' was not found.");
            // Returning the initialized empty map
        } catch (IOException e) {
            // Handle other IOExceptions
            System.err.println("Error: An unexpected I/O error occurred while reading the file. " + e.getMessage());
            // Returning the initialized empty map
        }

        return wordCountMap;
    }
    
    public static void main(String[] args) {
        // Quick informal test snippet you can use to test it later
        // Map<String, Integer> result = countWordFrequency("sample.txt");
        // System.out.println(result);
    }
}
