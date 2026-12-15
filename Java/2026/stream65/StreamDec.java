import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.stream.Stream;

public class StreamDec {
     public static void main(String[] args) {
        // Day 31
        // I. 47. Generate the Fibonacci Sequence Using Streams
        Stream.iterate(new int[]{0,1}, fib ->new int[] {fib[1],fib[0]+fib[1]}).limit(10).map(fib->fib[0]).forEach(System.out::println);

        //II. 48. Generate a List of Random Numbers Using Streams
        List<Integer> randomList=Stream.generate(()->new Random().nextInt()).limit(10).toList();
        System.out.println(randomList);
        //III. 49. Flatten a List of Lists into a Single List
        // List<List<Integer>> listOfLists = List.of(
        //     List.of(1, 2, 3),
        //     List.of(4, 5, 6),
        //     List.of(7, 8, 9)
        // );
        // List<Integer> flattened = listOfLists.stream().flatMap(List::stream).toList();
        // System.out.println("Flattened : "+flattened);

        //IV .50. Find the Sum of All Even Numbers in a Nested List
        // List<List<Integer>> listOfLists = List.of(
        //     List.of(1, 2, 3),
        //     List.of(4, 5, 6),
        //     List.of(7, 8, 9)
        // );
        //        int SumOfEven = listOfLists.stream().flatMap(List::stream).filter(el -> el%2==0).mapToInt(Integer::intValue).sum();
        // System.out.println("SumOfEven : "+SumOfEven);

        // v :52. Find the Longest Palindrome in a List of Strings
        List<String> words = List.of("madam", "racecar", "apple", "banana", "level");
        String longestPalindrome = words.stream()
            .filter(word -> word.equals(new StringBuilder(word).reverse().toString())).max(Comparator.comparingInt(String::length)).orElse("");

        System.out.println("LongestPalindrome Length : " + longestPalindrome);

        // vi 53. Find the Shortest Palindrome in a List of Strings
        String shortestPalindrome = words.stream()
            .filter(word -> word.equals(new StringBuilder(word).reverse().toString())).max(Comparator.comparingInt(String::length)).orElse("");

        System.out.println("Shortest Palindrome Length : " + shortestPalindrome);


     }
}
