import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.math.BigDecimal;
import java.util.stream.Collectors;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.IntStream;
// Stream
import java.util.stream.Stream;
import java.util.Arrays;

class Student {
    String name;
    int score;

    Student(String name, int score) {
        this.name = name;
        this.score = score;
    }
}

public class Main {

    public static void main(String[] args) {

        // List<String> list = Arrays.asList("ADC", "BD", "EEC", "MODaD");
        // .collect(Collectors.groupingBy(String::length, Collectors.counting()));
        // map.forEach((key, value) -> System.out.println(key + ": " + value));
        // Map<Integer, List<String>> map = list.stream()
        // .collect(Collectors.groupingBy(String::length));

        // map.forEach((length, items) ->
        // System.out.println("Length " + length + " (Count: " + items.size() + "): " +
        // items)
        // );
        // 21. Find Nth Largest Element in a List
        // Question: Find the 3rd largest element in a list.

        // List<Integer> numbers = Arrays.asList(10, 20, 50, 40, 30);
        // numbers.stream().sorted(Comparator.reverseOrder()).skip(2).findFirst().ifPresent(System.out::println);
        // 22. Find All Palindromic Strings
        // Question: Find all strings that are palindromes in a list.

        // List<String> words = Arrays.asList("radar", "level", "world", "java");
        // words.stream().filter(word-> word.equals(new
        // StringBuilder(word).reverse().toString()))
        // .forEach(System.out::println);
        // 23. Reverse Each String in a List
        // Question: Reverse each string in a list.

        // List<String> words = Arrays.asList("Java", "Stream", "API");
        // words.stream().map(word -> new StringBuilder(word).reverse().toString())
        // .forEach(System.out::println);

        // 24. Filter and Convert Map to List
        // Question: Given a map, filter entries with values greater than 10 and collect
        // keys into a list.

        // Map<String, Integer> map = Map.of("A", 5, "B", 15, "C", 10, "D", 20);
        // map.entrySet().stream()
        // .filter(entry -> entry.getValue() > 10)
        // .map(Map.Entry::getKey)
        // .forEach(System.out::println);
        // 25. Remove Duplicates Without Collectors
        // Question: Remove duplicates from a list using distinct().

        // List<Integer> numbers = Arrays.asList(1, 2, 3, 2, 4, 3, 5);
        // numbers.stream().distinct().forEach(System.out::println);

        // How to find duplicates strings in a list using streams?
        // List<String> words = Arrays.asList("Java", "Stream", "API", "Java");
        // words.stream().filter(word -> Collections.frequency(words, word) >
        // 1).distinct().forEach(System.out::println);
        // Another Approach
        // words.stream().collect(Collectors.groupingBy(word -> word,
        // Collectors.counting()))
        // .entrySet().stream()
        // .filter(entry -> entry.getValue() > 1)
        // .map(Map.Entry::getKey)
        // .forEach(System.out::println);
        // 26. Find the Most Frequent Character in a String
        // Question: Find the most frequent character in a string.

        // String input = "success";
        // char mostFrequent= input.chars().mapToObj(ele->
        // (char)ele).collect(Collectors.groupingBy(c->c,Collectors.counting())).entrySet().stream().max(Map.Entry.comparingByValue()).map(Map.Entry::getKey).orElseThrow();

        // System.out.println("Most Frequent -> "+mostFrequent);

        // 27. Find Common Elements Between Two Lists
        // Question: Find common elements between two lists.

        // List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5);
        // List<Integer> list2 = Arrays.asList(3, 4, 5, 6, 7);
        // List<Integer>
        // resultList=list1.stream().filter(list2::contains).collect(Collectors.toList());
        // System.out.println("Result List : "+resultList);
        // 28. Find the Sum of Squares of Even Numbers
        // Question: Calculate the sum of squares of all even numbers in a list.

        // List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
        // long sumOfSquares = numbers.stream()
        // .filter(n -> n % 2 == 0)
        // .mapToLong(n->n*n).sum();

        // System.out.println("Sum Of Squares -> " + sumOfSquares);
        // 29. Partition Strings by Palindrome
        // Question: Partition strings into palindromes and non-palindromes.

        // List<String> words = Arrays.asList("radar", "level", "java", "stream");
        // Map<Boolean,List<String>> map=
        // words.stream().collect(Collectors.partitioningBy(ele -> ele.equals(new
        // StringBuilder(ele).reverse().toString())));

        // System.out.println("Not a Palindrome : "+map.get(false));
        // System.out.println("Palindrome : "+ map.get(true));

        // 30. Skip and Limit Elements
        // Question: Skip the first 3 elements and limit the result to the next 2.

        // List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        // List<Integer>
        // result=numbers.stream().skip(3).limit(2).collect(Collectors.toList());
        // System.out.println("Result : -> "+result);
        // 31. Find the Longest Word from a Sentence
        // Question: Find the longest word in a sentence using Streams.

        // String sentence = "Java Stream API is very powerful";
        // String longestWord = java.util.Arrays.stream(sentence.split("\\s+"))
        // .max(Comparator.comparingInt(String::length))
        // .orElse("");

        // System.out.println("Longest word: " + longestWord);

        // 32. Compute Cartesian Product of Two Lists
        // Question: Compute the Cartesian product of two lists of integers.

        // List<Integer> list1 = Arrays.asList(1, 2, 3);
        // List<Integer> list2 = Arrays.asList(4, 5);
        // List<String>
        // list=list1.stream().flatMap(i->list2.stream().map(j->"("+i+","+j+")")).collect(Collectors.toList());
        // System.out.println("List : "+list);

        // 33. Find Top N Highest Scoring Students
        // Question: From a list of students, find the top 3 by score.

        // List<Student> students = Arrays.asList(
        // new Student("Alice", 85),
        // new Student("Bob", 92),
        // new Student("Charlie", 88),
        // new Student("Dave", 78),
        // new Student("Eve", 91));

        // List<String> topStudents =
        // students.stream().sorted(Comparator.comparingInt((Student s) ->
        // s.score).reversed())
        // .limit(3).map(s -> s.name).collect(Collectors.toList());
        // System.out.println("Top Students : " + topStudents);

        // 34. Group by First Character
        // Question: Group a list of strings by their first character.

        // List<String> words = Arrays.asList("apple", "banana", "avocado", "blueberry",
        // "cherry");
        // Map<Character, List<String>> groupedByFirstChar =
        // words.stream().collect(Collectors.groupingBy(c->c.charAt(0)));
        // System.out.println("GroupedByFirstChar : "+groupedByFirstChar);

        // 35. Custom Reduce to Concatenate Strings
        // Question: Concatenate strings in reverse order using reduce.

        // List<String> words = Arrays.asList("Stream", "API", "is", "awesome");
        // String reversedConcatenation = words.stream().reduce((w1,w2)->w2+"
        // "+w1).orElse("");
        // System.out.println(reversedConcatenation);

        // 36. Find Median of a List
        // Question: Find the median of a list of integers.

        // List<Integer> numbers = Arrays.asList(3, 1, 4, 2, 5);
        // List<Integer> sorted =
        // numbers.stream().sorted().collect(Collectors.toList());
        // int medianResult= sorted.size()%2==0?
        // (sorted.get(sorted.size()/2-1)+sorted.get(sorted.size()/2))/2 :
        // sorted.get(sorted.size()/2);
        // System.out.println("Median : "+medianResult);
        // 37. Collect Nested Map by Grouping
        // Question: Group employees by department and then by age.

        // List<Employee> employees = Arrays.asList(
        // new Employee("Alice", "HR", 25),
        // new Employee("Bob", "IT", 30),
        // new Employee("Charlie", "HR", 30),
        // new Employee("Somanth", "HR", 30),

        // new Employee("Dave", "IT", 25));
        // employees.stream().collect(Collectors.groupingBy(e -> e.department,
        // Collectors.groupingBy(e -> e.age)))
        // .forEach((department, ageMap) -> {
        // System.out.println("Department: " + department);
        // ageMap.forEach((age, empList) -> {
        // System.out.println(" Age: " + age);
        // empList.forEach(emp -> System.out.println(" Employee: " + emp.name));
        // });
        // });

        // Hello
        // System.out.println("Hello, World!");
        // random problem of steams ask
        // Q . Find the average score of students in a list.
        // List<Student> students1 = Arrays.asList(
        // new Student("Alice", 85),
        // new Student("Bob", 92),
        // new Student("Charlie", 88),
        // new Student("Dave", 78),
        // new Student("Eve", 91));
        // students1.stream().mapToInt(s -> s.score).average().ifPresent(avg ->
        // System.out.println("Average Score: " + avg));

        // Give next
        // Q. Find the names of students who scored above 90. dont recomment solution
        // List<String> highScoringStudents = students1.stream().filter(s -> s.score >
        // 90).map(s -> s.name).collect(Collectors.toList());
        // System.out.println("High Scoring Students: " + highScoringStudents);
        // Q3 : Find the student with the highest score in a list.
        // students1.stream().max(Comparator.comparingInt(s->s.score)).ifPresent(highestStudent
        // -> System.out.println("Student with Highest Score: " + highestStudent.name));
        // Q4 : ask random problem of streams
        // sort base on descending order of score and print the names of students in
        // that order.
        // List<String> sortedStudents =
        // students1.stream().sorted(Comparator.comparingInt((Student s) ->
        // s.score).reversed()).map(s -> s.name).collect(Collectors.toList());
        // System.out.println("Sorted Students: " + sortedStudents);
        // Q5 : ask next question of streams
        // sort name wise in ascending order and print the names of students in that
        // order.
        // List<String> sortedByNameStudents =
        // students1.stream().sorted(Comparator.comparing((Student s) -> s.name)).map(s
        // -> s.name).collect(Collectors.toList());
        // System.out.println("Sorted by Name Students: " + sortedByNameStudents);

        // triplet sum having target sum using stream
        // List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        // int targetSum = 9;
        // List<Integer>> triplets = numbers.stream()
        // .flatMap(i -> numbers.stream()
        // .flatMap(j -> numbers.stream()
        // .filter(k -> i + j + k == targetSum)
        // .map(k -> Arrays.asList(i, j, k))))
        // .distinct()
        // .collect(Collectors.toList());
        // System.out.println("Triplets with target sum " + targetSum + ": " +
        // triplets);
        // above will take O(n^3) time complexity, we can optimize it using two pointer
        // approach but that will not be possible using streams.
        // for(int i=0;i<numbers.size()-2;i++){
        // int left=i+1;
        // int right=numbers.size()-1;
        // while(left<right){
        // int sum=numbers.get(i)+numbers.get(left)+numbers.get(right);
        // if(sum==targetSum){
        // System.out.println("Triplet : "+numbers.get(i)+" "+numbers.get(left)+"
        // "+numbers.get(right));
        // left++;
        // right--;
        // }else if(sum<targetSum){
        // left++;
        // }else{
        // right--;
        // }
        // }
        // }
        // ask some stream
        // Q6: return a list of even numbers from the given list
        // List<Integer> evenNumbers =
        // numbers.stream().sorted(Comparator.reverseOrder()).filter(n -> n % 2 ==
        // 0).collect(Collectors.toList());
        // System.out.println("Even Numbers: " + evenNumbers);
        // Q7: Convert a list of strings to uppercase and collect them into a List.
        // List<String> words = Arrays.asList("java", "stream", "api","api");
        // List<String>
        // upperCaseWords=words.stream().map(String::toUpperCase).collect(Collectors.toList());
        // System.out.println("Uppercase Words: " + upperCaseWords);

        // Find the second-highest number from an integer list.
        // Integer secondHighest =
        // numbers.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(null);
        // another approach is to use max and filter
        // Integer secondHighestAlt = numbers.stream().distinct().filter(n -> n <
        // numbers.stream().max(Integer::compareTo).orElse(Integer.MIN_VALUE)).max(Integer::compareTo).orElse(null);
        // System.out.println("Second Highest: " + secondHighest);
        // System.out.println("Second Highest (Alternative): " + secondHighestAlt);
        // Count the frequency of each word in a list using Collectors.groupingBy().
        // Map<String, Long> wordFrequency =
        // words.stream().collect(Collectors.groupingBy(String::toLowerCase,
        // Collectors.counting()));
        // System.out.println("Word Frequency: " + wordFrequency);
        // Given a list of employees, find the highest-paid employee from a specific
        // department.
        // List<Employee> employees1 = Arrays.asList(
        // new Employee("Alice", "HR", 25),
        // new Employee("Bob", "IT", 30),
        // new Employee("Charlie", "HR", 30),
        // new Employee("Somanth", "HR", 30),
        // new Employee("Dave", "IT", 25));
        // String department = "HR";
        // employees1.stream().filter(e ->
        // e.department.equals(department)).max(Comparator.comparingInt(e ->
        // e.age)).ifPresent(highestPaid -> System.out.println("Highest Paid in " +
        // department + ": " + highestPaid.name));

        // Day 07 : Stream and lambda Expressions random questions

        // Q1. From the list below, find all names that start with a vowel. (aeiou)
        // List<String> names = Arrays.asList("Aarav", "Maya", "Ishaan", "Rohan", "Uma",
        // "Neha");
        // filter required s.startsWith("A") || s.startsWith("E") || s.startsWith("I")
        // || s.startsWith("O") || s.startsWith("U")
        // List<String> namesStartingWithVowel = names.stream()
        // .filter(s -> s.toLowerCase().startsWith("a") ||
        // s.toLowerCase().startsWith("e") ||
        // s.toLowerCase().startsWith("i") || s.toLowerCase().startsWith("o") ||
        // s.toLowerCase().startsWith("u"))
        // .collect(Collectors.toList());
        // List<String> namesStartingWithVowel = names.stream().filter(s ->
        // s.toLowerCase().startsWith("a") || s.toLowerCase().startsWith("e") ||
        // s.toLowerCase().startsWith("i") || s.toLowerCase().startsWith("o") ||
        // s.toLowerCase().startsWith("u")).collect(Collectors.toList());
        // System.out.println("Names starting with a vowel: " + namesStartingWithVowel);

        // Q2. Find the distinct even numbers and sort them in ascending order.
        // List<Integer> numbers = Arrays.asList(12, 7, 4, 12, 9, 6, 4, 15, 2);
        // numbers.stream().distinct().filter(n -> n % 2 ==
        // 0).sorted().forEach(System.out::println);

        // Q3. Find the longest word in the list.
        // List<String> words = Arrays.asList("lambda", "stream", "function", "java",
        // "expression");
        // words.stream().max(Comparator.comparingInt(String::length)).ifPresent(longestWord
        // -> System.out.println("Longest Word: " + longestWord));

        // Q4. Group the words by their length.
        // List<String> words = Arrays.asList("red", "blue", "gold", "violet", "green",
        // "indigo");
        // Map<Integer, List<String>> groupedByLength =
        // words.stream().collect(Collectors.groupingBy(String::length));
        // groupedByLength.forEach((length, wordList) -> System.out.println("Length " +
        // length + ": " + wordList));

        // Q5. Count how many times each word appears.
        // List<String> words = Arrays.asList("tea", "coffee", "tea", "juice", "coffee",
        // "tea", "water");
        // Map<String, Long> wordCount =
        // words.stream().collect(Collectors.groupingBy(word -> word,
        // Collectors.counting()));
        // wordCount.forEach((word, count) -> System.out.println(word + ": " + count));

        // Q6. Find the second-highest distinct number.
        // List<Integer> numbers = Arrays.asList(31, 18, 42, 31, 27, 42, 35, 18);
        // Integer secondHighest =
        // numbers.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(null);
        // System.out.println("Second Highest Distinct Number: " + secondHighest);

        // Q7. Flatten the nested lists into one list and keep only numbers greater than
        // 5.
        // List<List<Integer>> nestedNumbers = Arrays.asList(
        // Arrays.asList(2, 6, 9),
        // Arrays.asList(4, 7),
        // Arrays.asList(1, 8, 3));

        // Q8. Partition the numbers into positive and negative values.
        // List<Integer> numbers = Arrays.asList(-8, 3, 0, -2, 11, 5, -6);

        // Q9. Find all palindromes in the list of words.
        // List<String> words = Arrays.asList("level", "stream", "civic", "java",
        // "radar", "kayak");

        // Q10. Calculate the sum of the squares of all odd numbers.
        // List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7);

        // Q11. Sort the words by length, then alphabetically when lengths are equal.
        // List<String> words = Arrays.asList("pear", "fig", "plum", "kiwi", "apple",
        // "date");

        // Q12. Find the common values between the two lists without duplicates.
        // List<Integer> first = Arrays.asList(4, 7, 2, 7, 9, 1);
        // List<Integer> second = Arrays.asList(3, 7, 1, 8, 2, 2);

        // day 09:
        // String str = "swiss";
        // Q1: first non repeating characters
        // str.chars()
        // .mapToObj(s -> (char) s)
        // .filter(s -> str.indexOf(s) == str.lastIndexOf(s))
        // indFirst().ifPresent(System.out::println);

        // :Count the frequency of each character in a string and return a
        // Map<Character, Long>
        // Map<Character, Long> mp = str.chars()
        // .mapToObj(s -> (char) s)
        // .collect(Collectors.groupingBy(s -> s, Collectors.counting()));

        // System.out.println("Map: " + mp);

        // q3:Reverse each word in a sentence while keeping the word order intact.

        // String sentence = "Somnath Laxman More";
        // String reverseSentence = Arrays.stream(sentence.split(" "))
        // .map(word -> new StringBuilder(word).reverse())
        // .collect(Collectors.joining(" "));

        // System.out.println(reverseSentence);

        // Find all duplicate characters or words in a list and print them once.
        // str.chars()
        // .mapToObj(s->(char)s)
        // .filter(s -> str.indexOf(s)!= str.lastIndexOf(s))
        // .distinct()
        // .forEach(System.out::println);
        // write another approach in future
        // Check whether two strings are anagrams.
        // String s1 = "sas";
        // String s2 = "ass";
        // boolean areAnagrams = Arrays.equals(
        // s1.chars().sorted().toArray(),
        // s2.chars().sorted().toArray()
        // );
        // System.out.println("Are anagrams: " + areAnagrams);
        // Day 10 :
        // Q1. Flatten Nested Lists and Deduplicate
        // Given List<List<String>> nestedTags, flatten all inner lists into a single
        // collection of distinct tags sorted alphabetically.
        // List<List<Integer>> list=
        // List.of(List.of(1,2,3,4),List.of(5,6,7,8),List.of(9,10));
        // List<Integer> updatedList=
        // list.stream().flatMap(List::stream).collect(Collectors.toList());
        // System.out.println("List :"+updatedList);
        // Q2. Safe toMap on Duplicate Keys
        // Given a list of Transaction(String id, String accountId, BigDecimal amount),
        // build a Map<String, BigDecimal> of total amount per accountId without
        // throwing IllegalStateException on duplicate keys.
        // List<Transaction> transactionList = List.of(
        // new Transaction("T1", "A1", new BigDecimal("10.50")),
        // new Transaction("T2", "A1", new BigDecimal("5.25")),
        // new Transaction("T3", "A2", new BigDecimal("8.00"))
        // );
        // Map<String, BigDecimal> result = transactionList.stream()
        // .collect(Collectors.toMap(
        // Transaction::accountId,
        // Transaction::amount,
        // BigDecimal::add
        // ));
        // System.out.println("Total per account: " + result);

        // Day :11
        // i.Remove leading and trailing spaces from all strings, then remove empty
        // strings.

        // List<String> values = Arrays.asList(" Java ", "", " Stream ", "API", " ");
        // List<String> result = values.stream()
        // .filter(Objects::nonNull)
        // .map(String::trim)
        // .filter(v -> !v.isBlank())
        // .toList();
        // System.out.println("Total per account: " + result);

        // ii. Find the shortest string from a list of strings.
        // values.stream()
        // .collect(Collectors.groupingBy(String::length))
        // .entrySet()
        // .stream()
        // .min(Map.Entry.comparingByKey())
        // .ifPresent(entry->System.out.println(entry.getValue()));
        // iii. Check whether all numbers in a list are positive.
        // List<Integer> numbers = Arrays.asList(12, 43, 8, 27);
        // boolean allPositive =numbers.stream().allMatch(n->n>0);
        // System.out.println(allPositive);

        // iv. Get the sum of digits of every number in a list.
        // List<Integer> numbers = Arrays.asList(12, 43, 8, 27);
        // List<Integer> digitSums = numbers.stream()
        // .map(number -> String.valueOf(number)
        // .chars().filter(Character::isDigit).map(c->c-'0')
        // .sum())
        // .collect(Collectors.toList());
        // System.out.println(digitSums);
        // Return distinct names in lowercase, sorted alphabetically.
        // List<String> names = Arrays.asList("Rahul", "rahul", "NEHA", "Neha", "Amit");
        // List<String> result
        // =names.stream().map(String::toLowerCase).distinct().sorted().collect(Collectors.toList());

        // System.out.println(result);

        // Day 12:
        // List<Employee> employees = Arrays.asList(
        // new Employee("Amit", "IT", 45000),
        // new Employee("Neha", "HR", 55000),
        // new Employee("Rohan", "IT", 72000),
        // new Employee("Priya", "Finance", 60000),
        // new Employee("Karan", "HR", 72000)
        // );
        // List<Employee>
        // result=employees.stream().filter(e->e.salary()>70000).toList();
        // System.out.println("Result"+result);

        // q2
        // List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30, 35, 40);
        // List<Integer> result=numbers.stream().filter(n->n%2==0).map(n->n*n).toList();

        // System.out.println("Result"+result);
        // q3
        // List<Double> salaries = Arrays.asList(
        // 45000.0, 55000.0, 72000.0, 60000.0, 72000.0, 85000.0
        // );

        // List<Integer>
        // result=numbers.stream().sorted(Comparator.reverseOrder()).skip(1).limit(1).toList();
        // System.out.println("Result"+result);

        // q4
        // List<Employee> employees = Arrays.asList(
        // new Employee("Amit", "IT", 45000),
        // new Employee("Neha", "HR", 55000),
        // new Employee("Rohan", "IT", 72000),
        // new Employee("Priya", "Finance", 60000),
        // new Employee("Karan", "HR", 72000),
        // new Employee("Meera", "Finance", 65000)
        // );
        // Map<String, Long> countDepartment = employees.stream()
        // .collect(Collectors.groupingBy(
        // e -> e.department(),
        // Collectors.counting()
        // ));

        // System.out.println("Result: " + countDepartment);

        // q5
        // List<Product> products = Arrays.asList(
        // new Product("Laptop", 75000),
        // new Product("Mobile", 35000),
        // new Product("Headphones", 5000),
        // new Product("Smart Watch", 12000),
        // new Product("Tablet", 28000)
        // );
        // List<Product> result = products.stream()
        // .sorted(Comparator.comparingDouble(Product::price)
        // .reversed())
        // .limit(3)
        // .toList();

        // Day 13
        // Q1
        // Find the average salary of employees.
        // List<Employee> employees = Arrays.asList(
        // new Employee("Amit", "IT", 45000),
        // new Employee("Neha", "HR", 55000),
        // new Employee("Rohan", "IT", 72000),
        // new Employee("Priya", "Finance", 60000),
        // new Employee("Karan", "HR", 72000)
        // );
        // employees.stream().mapToInt(Employee::salary).average().ifPresent(avg ->
        // System.out.println("Average Salary: " + avg));
        // Q2
        // Find the top three highest-priced products.
        // List<Product> products = Arrays.asList(
        // new Product("Laptop", 75000),
        // new Product("Mobile", 35000),
        // new Product("Headphones", 5000),
        // new Product("Smart Watch", 12000),
        // new Product("Tablet", 28000)
        // );
        // products.stream().sorted(Comparator.comparingDouble(Product::price).reversed()).limit(3).forEach(p
        // -> System.out.println("Product: " + p.name() + ", Price: " + p.price()));

        // Q3
        // Find the employees whose salary is greater than 60,000.
        // List<Employee> employees1 = Arrays.asList(
        // new Employee("Amit", "IT", 45000),
        // new Employee("Neha", "HR", 55000),
        // new Employee("Rohan", "IT", 72000),
        // new Employee("Priya", "Finance", 60000),
        // new Employee("Karan", "HR", 72000)
        // );
        // employees1.stream().filter(e -> e.salary() > 60000).forEach(e ->
        // System.out.println("Employee: " + e.name() + ", Salary: " + e.salary()));

        // Q4
        // Group employees by department and calculate the average salary for each
        // department.

        // List<Employee> employees2 = Arrays.asList(
        // new Employee("Amit", "IT", 45000),
        // new Employee("Neha", "HR", 55000),
        // new Employee("Rohan", "IT", 72000),
        // new Employee("Priya", "Finance", 60000),
        // new Employee("Karan", "HR", 72000),
        // new Employee("Meera", "Finance", 65000)
        // );
        // Map<String, Double> averageSalaryByDepartment = employees2.stream()
        // .collect(Collectors.groupingBy(
        // Employee::department,
        // Collectors.averagingInt(Employee::salary)
        // ));
        // averageSalaryByDepartment.forEach((department, avgSalary) ->
        // System.out.println("Department: " + department + ", Average Salary: " +
        // avgSalary));

        // Q5
        // Calculate the total transaction amount for each account.

        // List<Transaction> transactions = Arrays.asList(
        // new Transaction("T1", "A101", new BigDecimal("1500")),
        // new Transaction("T2", "A102", new BigDecimal("3000")),
        // new Transaction("T3", "A101", new BigDecimal("2500")),
        // new Transaction("T4", "A103", new BigDecimal("1000"))
        // );
        // transactions.stream()
        // .collect(Collectors.groupingBy(
        // Transaction::accountId,
        // Collectors.mapping(Transaction::amount, Collectors.reducing(BigDecimal.ZERO,
        // BigDecimal::add))
        // ))
        // .forEach((accountId, totalAmount) -> System.out.println("Account: " +
        // accountId + ", Total Amount: " + totalAmount));

        // List<Employee> employees = Arrays.asList(
        // new Employee("Amit", "IT", 45000),
        // new Employee("Neha", "HR", 55000),
        // new Employee("Rohan", "IT", 72000),
        // new Employee("Priya", "Finance", 60000),
        // new Employee("Karan", "HR", 72000),
        // new Employee("Meera", "Finance", 65000)
        // );

        // day 14

        // q1: Group employees by department and find the highest-paid employee in each
        // department.
        // Map<String, Employee> highestPaidByDepartment = employees.stream()
        // .collect(Collectors.groupingBy(
        // Employee::department,
        // Collectors.collectingAndThen(
        // Collectors.maxBy(Comparator.comparingInt(Employee::salary)),
        // Optional::get
        // )
        // ));
        // System.out.println("Highest Paid by Department:");
        // highestPaidByDepartment.forEach((department, employee) ->
        // System.out.println("Department: " + department + ", Employee: " +
        // employee.name() + ", Salary: " + employee.salary())
        // );

        // q2:Find all account IDs having a total transaction amount greater than 2000.
        // List<Transaction> transactions = Arrays.asList(
        // new Transaction("T1", "A101", new BigDecimal("1500")),
        // new Transaction("T2", "A102", new BigDecimal("3000")),
        // new Transaction("T3", "A101", new BigDecimal("2500")),
        // new Transaction("T4", "A103", new BigDecimal("1000")),
        // new Transaction("T5", "A102", new BigDecimal("1200"))
        // );
        // transactions.stream()
        // .collect(Collectors.groupingBy(
        // Transaction::accountId,
        // Collectors.mapping(Transaction::amount, Collectors.reducing(BigDecimal.ZERO,
        // BigDecimal::add))
        // ))
        // .entrySet().stream()
        // .filter(entry -> entry.getValue().compareTo(new BigDecimal("2000")) > 0)
        // .forEach(entry -> System.out.println("Account: " + entry.getKey() + ", Total
        // Amount: " + entry.getValue()));

        // q3: Find the average transaction amount for each account.
        // transactions.stream()
        // .collect(Collectors.groupingBy(
        // Transaction::accountId,
        // Collectors.averagingDouble(t -> t.amount().doubleValue())
        // ))
        // .forEach((accountId, avgAmount) -> System.out.println("Account: " + accountId
        // + ", Average Amount: " + avgAmount));

        // q4: Find the product with the highest price.
        // List<Product> products = Arrays.asList(
        // new Product("Laptop", 75000),
        // new Product("Mobile", 35000),
        // new Product("Headphones", 5000),
        // new Product("Smart Watch", 12000),
        // new Product("Tablet", 28000)
        // );
        // products.stream()
        // .max(Comparator.comparingDouble(Product::price))
        // .ifPresent(product -> System.out.println("Product with Highest Price: " +
        // product.name() + ", Price: " + product.price()));

        // q5: Find the total salary of employees in each department.
        // employees.stream()
        // .collect(Collectors.groupingBy(
        // Employee::department,
        // Collectors.summingInt(Employee::salary)
        // ))
        // .forEach((department, totalSalary) -> System.out.println("Department: " +
        // department + ", Total Salary: " + totalSalary));
        // }

        // day 15
        // q1 : Find the employee with the lowest salary in each department.
        // Map<String, Employee> lowestPaidByDepartment = employees.stream()
        // .collect(Collectors.groupingBy(
        // Employee::department,
        // Collectors.collectingAndThen(
        // Collectors.minBy(Comparator.comparingInt(Employee::salary)),
        // Optional::get
        // )
        // ));
        // System.out.println("Lowest Paid by Department:");
        // lowestPaidByDepartment.forEach((department, employee) ->
        // System.out.println("Department: " + department + ", Employee: " +
        // employee.name() + ", Salary: " + employee.salary())
        // );

        // q2 : Find the total number of transactions for each account.
        // Map<String, Long> transactionCountByAccount = transactions.stream()
        // .collect(Collectors.groupingBy(
        // Transaction::accountId,
        // Collectors.counting()
        // ));
        // System.out.println("Transaction Count by Account:");
        // transactionCountByAccount.forEach((accountId, count) ->
        // System.out.println("Account: " + accountId + ", Transaction Count: " + count)
        // );
        // q3 : Find the product with the lowest price.
        // employees.stream()
        // .min(Comparator.comparingInt(Employee::salary))
        // .ifPresent(employee -> System.out.println("Employee with Lowest Salary: " +
        // employee.name() + ", Salary: " + employee.salary()));
        // q4 : Find the average salary of employees in each department.
        // Map<String, Double> averageSalaryByDepartment = employees.stream()
        // .collect(Collectors.groupingBy(
        // Employee::department,
        // Collectors.averagingInt(Employee::salary)
        // ));
        // System.out.println("Average Salary by Department:");
        // averageSalaryByDepartment.forEach((department, avgSalary) ->
        // System.out.println("Department: " + department + ", Average Salary: " +
        // avgSalary)
        // );
        // q5 : Find the account with the highest total transaction amount.
        // Map<String, BigDecimal> totalAmountByAccount = transactions.stream()
        // .collect(Collectors.groupingBy(
        // Transaction::accountId,
        // Collectors.mapping(Transaction::amount, Collectors.reducing(BigDecimal.ZERO,
        // BigDecimal::add))
        // ));
        // totalAmountByAccount.entrySet().stream()
        // .max(Map.Entry.comparingByValue())
        // .ifPresent(entry -> System.out.println("Account with Highest Total Amount: "
        // + entry.getKey() + ", Total Amount: " + entry.getValue()));

        // Day 16:
        // q1 : Find the employee with the highest salary in each department.
        // change question
        // 1. Find the Sum of All Elements in a List
        // List<Integer> list=List.of(1,2,3,4,5);
        // int sum=list.stream().mapToInt(Integer::intValue).sum();
        // System.out.println("Sum : "+sum);
        // 2. Find the Product of All Elements in a List
        // int product=list.stream().reduce(1,(a,b)->a*b);
        // System.out.println("Product : "+product);
        // 3. Find the Average of All Elements in a List
        // double average=list.stream().mapToInt(Integer::intValue).average().orElse(0);
        // System.out.println("Average : "+average);

        // 4. Find the Maximum Element in a List
        // int maxElement=list.stream().max(Integer::compare).orElse(0);
        // System.out.println("MAximum : "+maxElement);

        // 5. Find the Minimum Element in a List
        // int minElement=list.stream().min(Integer::compare).orElse(0);
        // System.out.println("Minimum : "+minElement);

        // Day 17 :
        // 6 . Count the Number of Elements in a List
        // long countElement=list.stream().count();
        // System.out.println("Count element : "+countElement);
        // 7. Check if a List Contains a Specific Element
        // int specific=3;
        // boolean isContain=list.stream().anyMatch(l->l==3);
        // System.out.println("Specific element : "+isContain);
        // 8. Filter Out Even Numbers from a List
        // List<Integer> evenNumbers =
        // numbers.stream().filter(n->n%2==0).collect(Collectors.toList());
        // 9. Convert a List of Strings to Uppercase
        // List<String> words = List.of("hello", "world");
        // List<String> upperCaseWords =
        // words.stream().map(String::toUpperCase).collect(Collectors.toList());
        // System.out.println(upperCaseWords);
        // 10. Convert a List of Integers to Their Squares
        // List<Integer> evenSquare=list.stream().map(l->l*l).toList();
        // System.out.println(evenSquare);

        // day 18

        // 12. Find the First Element in a List
        // int firstElement=list.stream().findFirst().orElse(0);
        // System.out.println("Fist Element :"+firstElement);
        // 13.
        // int lastElement=list.stream().reduce((a,b) ->b).orElse(0);

        // System.out.println("Last Element :"+lastElement);
        // 15. Check if Any Element in a List Satisfies a Condition
        // boolean anyMatchElement=list.stream().anyMatch(a ->a%2==0);

        // System.out.println("Any Match Element :"+anyMatchElement);
        // 16. Check if All Element in a List Satisfies a Condition
        // boolean allMatchElement=list.stream().allMatch(a ->a%2==0);

        // System.out.println("All Match Element :"+allMatchElement);

        // 16. Remove Duplicate Elements from a List
        // List<Integer> numbers = List.of(1, 2, 2, 3, 4, 4, 5);
        // List<Integer> uniqueNumbers = numbers.stream()
        // .distinct()
        // .collect(Collectors.toList());
        // System.out.println("Unique Numbers: " + uniqueNumbers);

        // Day 19
        // 20. Sort a List of Strings by Their Length
        // List<String> words1 = List.of("apple", "banana", "kiwi");
        // List<String> sortListByLength =
        // words1.stream().sorted(Comparator.comparingInt(String::length)).toList();
        // System.out.println("sortListByLength: " + sortListByLength);

        // 21.21. Find the Sum of Digits of a Number
        // int number = 12345;
        // int sum =
        // String.valueOf(number).chars().map(Character::getNumericValue).sum();
        // System.out.println("Sum of : " + sum);

        // 22. Find the Factorial of a Number
        // int number1 = 5;
        // int factorial = IntStream.rangeClosed(1, number1).reduce(1,(a,b)->a*b);
        // System.out.println("factoria : " + factorial);

        // 23. Find the Second-Largest Element in a List

        // List<Integer> numbers = List.of(1, 2, 3, 4, 5);
        // int secondLargest =
        // numbers.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(0);
        // System.out.println("secondLargest: " + secondLargest);

        // 24. Find the Second-Smallest Element in a List
        // int secondSmallest = numbers.stream().sorted().skip(1).findFirst().orElse(0);
        // System.out.println("secondSmallest: " + secondSmallest);

        /// Day 20 : Third Highest Number2
        ///
        // int
        // thirdLargest=numbers.stream().sorted(Comparator.reverseOrder()).skip(2).findFirst().orElse(0);
        // System.out.println("Third : "+thirdLargest);
        // 26. Find the Shortest String in a List
        // 26. Find the Shortest String in a List
        // List<String> words = List.of("apple", "banana", "kiwi");
        // String shortest =
        // words.stream().min(Comparator.comparingInt(String::length)).orElse("");
        // System.out.println("Shortest : "+shortest);

        // 27. 27. Group a List of Strings by Their Length
        // Map<Integer, List<String>> groupedByLength =
        // words.stream().collect(Collectors.groupingBy(String::length));
        // System.out.println("GroupedByLength : "+groupedByLength);

        // 28 :
        // List<Person> people= List.of(
        // new Person("Alice", 25),
        // new Person("Bob", 30),
        // new Person("Charlie", 25)
        // );

        // Map<Integer,List<Person>>
        // groupingByAge=people.stream().collect(Collectors.groupingBy(Person::age));
        // System.out.println("Grouped by Age: " + groupingByAge);
        // 29. Partition a List of Integers into Even and Odd Numbers
        // Map<Boolean,List<Integer>>
        // partitioningByEvenAndOdd=numbers.stream().collect(Collectors.partitioningBy(n->n%2==0));
        // System.out.println( "Partitioning By Even And Odd Age: " +
        // partitioningByEvenAndOdd);
        // Day 21 :

        // day 26 : going one
        // day 27 : going on
        // 30. Merge Two Lists into a Single List
        // List<Integer> list1 = List.of(1, 2, 3);
        // List<Integer> list2 = List.of(4, 5, 6, 3, 2, 1);
        // List<Integer>
        // mergeList=Stream.concat(list1,list2).collect(Collectors.toList());

        // System.out.println("MergeList : "+mergeList);

        // 31. Find the Intersection of Two Lists
        // List<Integer> interSectionList = list1.stream().filter(list2::contains).toList();
        // System.out.println("Intersection List : "+interSectionList);
        // 32: Find the Union of Two Lists
        // List<Integer> unionList = Stream.concat(list1.stream(), list2.stream()).distinct().toList();
        // System.out.println("Union List : "+unionList);

        // 33.
        // List<Integer> difference = list1.stream().filter(n -> !list2.contains(n)).toList();
        // System.out.println("difference : "+difference);
        // 34. Count the Occurrences of Each Element in a List
        // List<String> words = List.of("apple", "banana", "apple", "orange");
        // Map<String, Long> occurrences = words.stream().collect(Collectors.groupingBy(s -> s, Collectors.counting()));
        // System.out.println("Occurrences: " + occurrences);
        // 35. Find the Longest Word in a List
        // String longestWord = words.stream().max(Comparator.comparingInt(String::length)).orElse("");
        // ;
        // System.out.println("Longest Word : "+ longestWord);
        // 36 . Find longest length
        // int longestLength = words.stream().mapToInt(String::length).max().orElse(0);
        // System.out.println("Longest Length : "+ longestLength);
        // 36. Count the Occurrences of Each Word in a String
        // String input = "hello world hello";
        // Map<String, Long> wordCounts = Arrays.stream(input.split(" "))
        //         .collect(Collectors.groupingBy(
        //                 word -> word,
        //                 Collectors.counting()));

        // Day 28
        // 35. Count the Occurrences of Each Character in a String
        // String input1 = "hello";
        // Map<Character, Long> charCounts = input1.chars().mapToObj(ch -> (char) ch)
        //         .collect(Collectors.groupingBy(c -> c, Collectors.counting()));
        // System.out.println("Each Character Count"+charCounts);

        // 37. Count the Occurrences of Each Vowel in a String
        // String input3 = "hello 3 world 4";
        // Map<Character, Long> vowelCounts = input3.chars()
        // .mapToObj(c -> (char)
        // c).filter(c->"aeiou".contains(String.valueOf(c))).collect(Collectors.groupingBy(id->id,Collectors.counting()));
        // System.out.println("Vowels Count"+vowelCounts);

        // 38. Count the Occurrences of Each Digit in a String
        // Map<Character, Long> occurrencesOfDigit = input3.chars()
        //         .mapToObj(c -> (char) c).filter(Character::isDigit)
        //         .collect(Collectors.groupingBy(id -> id, Collectors.counting()));
        // System.out.println("Occurence Digit Count"+ occurrencesOfDigit);

        // 39. Reverse a List Using Streams

        // List<Integer> numbers = List.of(1, 2, 3, 4, 5);
        // int n = numbers.size();
        // List<Integer> reverseNumbers=numbers.reversed();
        // List<Integer> revIntegers = IntStream.range(0, numbers.size()).mapToObj(i -> numbers.get(n - 1 - i))
        //         .collect(Collectors.toList());
        // System.out.println(revIntegers);
        // 40. Reverse a String Using Streams

        // String input5 = "hello";
        // using stream
        // String reversed = input5.chars().mapToObj(c -> String.valueOf((char) c)).reduce("", (a, b) -> b + a);
        // System.out.println("Reverses String : " + reversed);

        // Day 29

        // Day-20 - 14 Dec
        // 41. Find the Most Frequent Element in a List
        // List<String> words1 = List.of("apple", "banana", "apple", "orange", "banana", "apple");
        // String mostFrequent = words.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet().stream()
        // .max(Map.Entry.comparingByValue()).map(Map.Entry::getKey).orElse(null);
        // System.out.println("MostFrequent Words : "+mostFrequent);

 // 43. Find the First Non-Repeated Character in a String

// Solution:

// String input12 = "hello";
// Character firstNonRepeated = input12.chars().mapToObj(c->(char) c).collect(Collectors.groupingBy(c->c,LinkedHashMap::new ,Collectors.counting())).entrySet().stream().filter(entry->entry.getValue()==1)
//     .map(Map.Entry::getKey).findFirst().orElse(null);
// System.out.println("First Non-Repeated Character: " + firstNonRepeated);

// 44 . 44. Find the First Repeated Character in a String
// Character firstRepeated = input12.chars().mapToObj(c->(char) c).collect(Collectors.groupingBy(c->c,LinkedHashMap::new ,Collectors.counting())).entrySet().stream().filter(entry->entry.getValue()>1)
//     .map(Map.Entry::getKey).findFirst().orElse(null);
// System.out.println("First Non-Repeated Character: " + firstRepeated);

// 45 . 45. Check if a String is a Palindrome

    // String input = "madam";
    // int n1=input.length();
    //  boolean isPalindrome=IntStream.range(0,n1/2).allMatch(
    //     i-> input.charAt(i) == input.charAt(n1-1-i)
    //  );

    //  System.out.println("Is Palindrome : "+isPalindrome);

    //  46. Find All Anagrams of a String from a List

        // List<String> words = List.of("listen", "silent", "enlist", "google", "inlets");
        // String target = "silent";
        // List<String> anagrams=words.stream().filter(word->Arrays.equals(word.chars().sorted().toArray(),
        //  target.chars().sorted().toArray())).toList();

        // System.out.println("Is  Anagrams : "+anagrams);

     //



        
    }

    public record Person(String name, int age) {
    }

    public record Transaction(String id, String accountId, BigDecimal amount) {
    }

    public record Product(String name, double price) {
    }
    // public static class Employee {
    // String name, department;
    // int salary;

    // Employee(String name, String department, int salary) {
    // this.name = name;
    // this.department = department;
    // this.salary = salary;
    // }
    // }
    public record Employee(String name, String department, int salary) {
    }

}
