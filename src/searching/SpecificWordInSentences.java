package searching;

public class SpecificWordInSentences {
    public static String findSentenceContainingWord(String[] sentences, String word) {
        String lowerWord = word.toLowerCase();

        for (String sentence : sentences) {
            if (sentence.toLowerCase().contains(lowerWord)) {
                return sentence;
            }
        }

        return "Not Found";
    }

    public static void main(String[] args) {
        String[] sentences = {
                "Java is a programming language",
                "Binary search is efficient",
                "Data structures are important"
        };

        String word = "search";
        System.out.println(findSentenceContainingWord(sentences, word));
    }
}
