import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.KeyStore.Entry;
import java.util.Arrays;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import org.w3c.dom.Text;

public class StreamDec {
        public static void main(String[] args) {
                // Day 31
                // I. 47. Generate the Fibonacci Sequence Using Streams
                // Stream.iterate(new int[]{0,1}, fib ->new int[]
                // {fib[1],fib[0]+fib[1]}).limit(10).map(fib->fib[0]).forEach(System.out::println);

                // II. 48. Generate a List of Random Numbers Using Streams
                // List<Integer> randomList=Stream.generate(()->new
                // Random().nextInt()).limit(10).toList();
                // System.out.println(randomList);
                // III. 49. Flatten a List of Lists into a Single List
                // List<List<Integer>> listOfLists = List.of(
                // List.of(1, 2, 3),
                // List.of(4, 5, 6),
                // List.of(7, 8, 9)
                // );
                // List<Integer> flattened =
                // listOfLists.stream().flatMap(List::stream).toList();
                // System.out.println("Flattened : "+flattened);

                // IV .50. Find the Sum of All Even Numbers in a Nested List
                // List<List<Integer>> listOfLists = List.of(
                // List.of(1, 2, 3),
                // List.of(4, 5, 6),
                // List.of(7, 8, 9)
                // );
                // int SumOfEven = listOfLists.stream().flatMap(List::stream).filter(el ->
                // el%2==0).mapToInt(Integer::intValue).sum();
                // System.out.println("SumOfEven : "+SumOfEven);

                // v :52. Find the Longest Palindrome in a List of Strings
                // List<String> words = List.of("madam", "racecar", "apple", "banana", "level");
                // String longestPalindrome = words.stream()
                // .filter(word -> word.equals(new
                // StringBuilder(word).reverse().toString())).max(Comparator.comparingInt(String::length)).orElse("");

                // System.out.println("LongestPalindrome Length : " + longestPalindrome);

                // vi 53. Find the Shortest Palindrome in a List of Strings
                // String shortestPalindrome = words.stream()
                // .filter(word -> word.equals(new
                // StringBuilder(word).reverse().toString())).max(Comparator.comparingInt(String::length)).orElse("");

                // System.out.println("Shortest Palindrome Length : " + shortestPalindrome);

                // Day 32
                // 54. Find the Longest Word in a String
                // String input = "hello world this is a test";
                // String longestWord = Arrays.stream(input.split("
                // ")).max(Comparator.comparingInt(String::length)).orElse("");
                // System.out.println(longestWord);
                // 2. 55 . 56. Find the Number of Words in a String
                // String input1 = "hello world this is a test";
                // long wordCount = Arrays.stream(input1.split(" ")).count();
                // 3. 57. Find the Number of Lines in a File

                // Path path = Paths.get("sample.txt");
                // long lineCount=Files.lines(path).count();
                // System.out.println("Line Count : "+ lineCount);
                // 4. 58. Find the Number of Characters in a File

                // long charCount = Files.lines(path).flatMapToInt(String::chars).count();
                // System.out.println("Character Count: "+charCount);

                // 5. Find the Number of Words in a File
                // long wordCount=Files.lines(path).flatMap(line->Arrays.stream(line.split("
                // "))).count();
                // System.out.println("WordCount"+wordCount);

                // Day : 33
                // 60. Find the Number of Unique Words in a File
                // long uniqueWords=Files.lines(path).flatMap(line->
                // Arrays.stream(line.split(""))).distinct().count();
                // System.out.println("Unique Words : "+ uniqueWords);
                // 61 : 61. Process a CSV File and Calculate Aggregate Statistics
                // Map<String,Double> averageSalaryByDepartment=Files.lines(path)
                // .skip(1).map(line->line.split(",")).collect(Collectors.groupingBy(
                // fields->fields[1],Collectors.averagingDouble(fields->Double.parseDouble(fields[2]))
                // ));
                // System.out.println("Average Salary by Department: " +
                // averageSalaryByDepartment);
                // 63. Parse and Validate JSON Payloads
                // String json =
                // "[{\"name\":\"Alice\",\"age\":25},{\"name\":\"Bob\",\"age\":30}]";
                // 65. Process Large Datasets in Parallel
                // List<Integer> numbers=IntStream.rangeClosed(1,1000000 ).boxed()
                // .collect(Collectors.toList());
                // long sum=numbers.parallelStream().mapToInt(Integer::intValue).sum();
                // System.out.println("Sum: "+sum);
                // 66. Handle Exceptions in Streams
                // List<String> numbers = List.of("1", "2", "three", "4");
                // List<?>resultNumbers= numbers.stream().flatMap(num->{
                // try {
                // return Stream.of(Integer.parseInt(num));
                // } catch (NumberFormatException e) {
                // // TODO: handle exception
                // return Stream.empty();
                // }
                // }).collect(Collectors.toList());
                // System.out.println("Numbers :"+resultNumbers);

                // 67. Use Custom Collectors to Calculate Statistics
                // List<Integer> numbers = List.of(1, 2, 3, 4, 5);
                // DoubleSummaryStatistics stats =
                // numbers.stream().collect(Collectors.summarizingDouble(Integer::intValue));
                // System.out.println("Stats: "+stats);

                // Day :35
                // 1. Print even numbers
                // List<Integer> numbers1 = Arrays.asList(3, 8, 1, 6, 10, 5);
                // List<Integer> result= numbers1.stream().filter(n->n%2==0).toList();
                // System.out.println("Test : "+result);
                // 2. Convert names to uppercase
                // List<String> names = Arrays.asList("Maya", "Ravi", "Lina");
                // List<Integer> result= names.stream().map(n->n.toUpperCase()).toList();
                // System.out.println("Test : "+result);

                // 3. Find the sum
                // List<Integer> numbers2 = Arrays.asList(4, 7, 2, 9);
                // int sum = numbers.stream().mapToInt(n -> n).sum();
                // System.out.println("Sum : " + sum);

                // 4. Keep words longer than 4 characters
                // List<String> words = Arrays.asList("stream", "code", "practice", "Java");
                // words.stream().filter(n -> n.length() > 3).forEach(System.out::println);

                // 5. Find the largest number
                // List<Integer> numbers3 = Arrays.asList(12, 5, 27, 9, 18);
                // int largest = numbers3.stream()
                // .mapToInt(n -> n)
                // .max()
                // .orElseThrow();
                // System.out.println("Largest : " + largest);

                // 68. Group Employees by Department and Calculate Average Salary

                // List<Employee> employees = List.of(
                // new Employee("Alice", "HR", 50000),
                // new Employee("Bob", "IT", 60000),
                // new Employee("Charlie", "HR", 55000));

                // Map<String, Double> averageSalaries = employees.stream()
                // .collect(Collectors.groupingBy(Employee::department,
                // Collectors.averagingDouble(Employee::salary)));
                // System.out.println("Average Salaries by Department: " + averageSalaries);

                // day 38
                // 68. Group Employees by Department and Calculate Average Salary
                // List<Employee> employees1 = List.of(
                // new Employee("Alice", "HR", 50000),
                // new Employee("Bob", "IT", 60000),
                // new Employee("Charlie", "HR", 55000)
                // );
                // employees1.stream()
                // .collect(Collectors.groupingBy(Employee::department,
                // Collectors.averagingDouble(Employee::salary)))
                // .forEach((department, avgSalary) -> System.out.println("Department: " +
                // department + ", Average Salary: " + avgSalary));

                // 69. Find the Employee with the Highest Salary in Each Department
                // employees1.stream()
                // .collect(Collectors.groupingBy(Employee::department,
                // Collectors.maxBy(Comparator.comparingDouble(Employee::salary))))
                // .forEach((department, employee) -> System.out.println("Department: " +
                // department + ", Employee with Highest Salary: " + employee.orElse(null)));

                // 70. Create a Custom Collector to Concatenate Employee Names
                // String concatenatedNames = employees1.stream()
                // .map(emp->emp.name).collect(Collectors.joining(","));

                // System.out.println("ConcatedNames : "+concatenatedNames);

                // 71: Find the Top N Highest-Paid Employees
                // List<Employee> employees = List.of(
                // new Employee("Alice", "HR", 50000),
                // new Employee("Bob", "IT", 60000),
                // new Employee("Charlie", "HR", 55000)
                // );
                // List<Employee> employees2=
                // employees.stream().sorted(Comparator.comparingDouble(Employee::salary).reversed()).limit(3).toList();
                // System.out.println("Top Employee 2 : "+employees2);

                // 70. Find the Top N Most Frequent Words in a Text File
                // Path path = Paths.get("sample.txt");
                // try (Stream<String> lines = Files.lines(path)){ {
                // List<String> topNWords = lines
                // .flatMap(line->Arrays.stream(line.split("")))
                // .collect(Collectors.groupingBy(s->s,Collectors.counting()))
                // .entrySet().stream()
                // .sorted(Map.Entry.<String,Long>comparingByValue().reversed())
                // .limit(3)
                // .map(Map.Entry::getKey)
                // .collect(Collectors.toList());

                // System.out.println("Top 3 words :"+topNWords);

                // }

                // }catch(IOException e){
                // System.out.println("Exception : "+e);

                // }

                // Day 39
                // String Manipulation Questions (71–80)
                // 71. Remove All Vowels from a String (aeiou)
                // String input = "hello world";
                // String result = input.chars().filter(c ->
                // !"aeiou".contains(String.valueOf((char)c)))
                // .mapToObj( c -> String.valueOf((char)c))
                // .collect(Collectors.joining(""));
                // System.out.println("Result :"+ result);

                // 72. Remove All Consonants from a String
                // String input = "hello world";
                // String result = input.chars().filter(c ->
                // "aeiou".contains(String.valueOf((char)c)))
                // .mapToObj( c -> String.valueOf((char)c))
                // .collect(Collectors.joining(""));
                // System.out.println("Result :"+ result);

                // 73. Remove All Digits from a String
                // String input = "hello 123 world";
                // String result = input.chars().filter(c -> !Character.isDigit(c))
                // .mapToObj( c -> String.valueOf((char)c))
                // .collect(Collectors.joining(""));
                // System.out.println("Result :"+ result);
                // 74. Remove All Special Characters from a String
                // String input = "hello @world!";
                // String result = input.chars()
                // .filter(c -> Character.isLetterOrDigit(c) || Character.isWhitespace(c) )
                // .mapToObj( c -> String.valueOf((char)c))
                // .collect(Collectors.joining(""));
                // System.out.println("Result :"+ result);
                // 75. Extract All Digits from a String and Sum Them
                // String input = "hello 123 world 456";
                // int result = input.chars()
                // .filter(c -> Character.isDigit(c) )
                // .map(Character::getNumericValue)
                // .sum();
                // System.out.println("Result :"+ result);

                // Day 40
                // 76. Count the Number of Words Starting with a Specific Letter
                // String input = "apple banana apricot cherry avocado aloch";
                // char specificLetter = 'a';
                // long countMax= Arrays.stream(input.split("
                // ")).filter(s->s.startsWith(String.valueOf(specificLetter))).count();
                // System.out.println("Count Max : "+countMax);

                // 77. Find the Longest Word in a List of Strings
                // List<String> words = List.of("apple", "banana", "apricot", "cherry",
                // "avocado");
                // String longestWord =
                // words.stream().max(Comparator.comparingInt(String::length)).orElse(null);
                // System.out.println("Longest Word :" + longestWord);
                // 78. Find the Shortest Word in a List of Strings
                // String shortestWord =
                // words.stream().min(Comparator.comparingInt(String::length)).orElse(null);
                // System.out.println("Shortest Word :" + shortestWord);

                // 79. Count the Number of Unique Characters in a String
                // String input11 = "hello world";
                // long uniqueCharCount = Arrays.stream(input11.split("
                // ")).flatMapToInt(String::chars).distinct().count();
                // System.out.println("Unique Char Count : "+uniqueCharCount);
                // 80. Reverse the Order of Words in a String
                // String input12 = "hello world this is a test";
                // String reversedWords = Arrays.stream(input12.split(" ")).reduce((a, b) -> b +
                // " " + a).orElse("");
                // System.out.println("Reversed Words : " + reversedWords);
                // stringbuilder
                // String reversedWords1 = Arrays.stream(input12.split("
                // ")).map(StringBuilder::new).map(StringBuilder::reverse).collect(Collectors.joining("
                // "));
                // System.out.println("Reversed Words : "+reversedWords1);

                // day 42
                // 81. Find the First Non-Repeated Character in a String
                // String input13 = "swiss";
                // Optional<String> firstNRC = Arrays.stream(input13.split(""))
                // .filter(c -> input13.indexOf(c) == input13.lastIndexOf(c)).findFirst();
                // System.out.println(firstNRC.get());
                // 82. Find the Last Non-Repeated Character in a String
                // String input14 = "swiss";
                // Optional<String> lastNRC =
                // Arrays.stream(input13.split("")).sorted(Comparator.reverseOrder())
                // .filter(c -> input13.indexOf(c) == input13.lastIndexOf(c)).findFirst();
                // System.out.println(lastNRC.get());
                // 83. Find the Most Frequent Character in a String
                // String input15 = "hello world";
                // Map<String, Long> mp = Arrays.stream(input15.split(""))
                // .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
                // System.out.println("Mp" + mp);
                // mp.entrySet().stream().max(Map.Entry.comparingByValue())
                // .ifPresent(entry -> System.out.println(("Most frequent: " + entry.getKey()
                // + " = " + entry.getValue())));

                // 84. Find the Least Frequent Character in a String
                // String input16 = "hello world";
                // mp.entrySet().stream().min(Map.Entry.comparingByValue())
                // .ifPresent(entry -> System.out.println(("Most frequent: " + entry.getKey()
                // + " = " + entry.getValue())));
                // dont read above file and give , give unique
                // 85. Find the First Repeated Character in a String
                // String input17 = "swiss";
                // Optional<String> firstRC = Arrays.stream(input17.split(""))
                // .filter(c -> input17.indexOf(c) != input17.lastIndexOf(c)).findFirst();
                // System.out.println("First Repeated Character : " + firstRC.get());

                // Day 43
                // give medium and unique questions dont read above file and give unique
                // questions
                // Q75 : change the case of each character in a string using streams
                // String input18 = "Hello World";
                // String changedCase = Arrays.stream(input18.split(""))
                // .map(c -> Character.isUpperCase(c.charAt(0)) ? c.toLowerCase() :
                // c.toUpperCase())
                // .collect(Collectors.joining(""));
                // System.out.println("Changed Case : " + changedCase);

                // 76. Extract All Words from a String and Count Their Occurrences
                // String input = "hello world hello";
                // Map<String, Long> wordCounts = Arrays.stream(input.split(" "))
                // .collect(Collectors.groupingBy(s -> s, Collectors.counting()));
                // System.out.println("Word Counts : " + wordCounts);
                // 77. Extract All Unique Words from a String
                // List<String> list = wordCounts.entrySet().stream().filter(g -> g.getValue()
                // == 1).map(g -> g.getKey()).toList();
                // System.out.println("List : " + list);

                // 78. Extract All Palindromic Words from a String

                // String input76 = "madam racecar apple banana level";
                // List<String> list2 = Arrays.stream(input76.split(" "))
                // .filter(c -> new StringBuilder(c).reverse().toString().equals(c)).toList();
                // System.out.println("Input : " + list2);

                // 79. Extract All Words Starting with a Specific Letter

                // Solution:

                // String input79 = "hello world this is a test";
                // List<String> wordsStartingWithT = Arrays.stream(input79.split(" "))
                // .filter(word -> word.startsWith("t")).toList();
                // System.out.println("Input 79 : " + wordsStartingWithT);
                // 80. Extract All Words Ending with a Specific Letter
                // String input80 = "hello world this is a test";
                // List<String> wordsEndingWithT = Arrays.stream(input80.split(" "))
                // .filter(word -> word.startsWith("t")).toList();
                // System.out.println("Input 80 : " + wordsEndingWithT);

                // Day 44
                // 75. Extract All Digits from a String and Sum Them
                // String input = "hello 123 world 456";
                // int sum =
                // input.chars().filter(Character::isDigit).map(Character::getNumericValue).sum();
                // System.out.println("Sum : "+sum);
                // 76. Extract All Words from a String and Count Their Occurrences
                // String input = "hello world hello";
                // Map<String,Long> mp= Arrays.stream(input.split("
                // ")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
                // System.out.println("Result : "+mp);

                // 77. Extract All Unique Words from a String
                // List<String> uWords=
                // mp.entrySet().stream().filter(v->v.getValue()==1).map(v->
                // v.getKey()).collect(Collectors.toList());
                // System.out.println("U Integers : "+uWords);
                // 78. Extract All Palindromic Words from a String
                // List<String> palindromicWords= Arrays.stream(input.split("
                // ")).filter(s->s.equals(new StringBuilder(s).reverse().toString())).toList();
                // System.out.println(" Palindromic Word : "+palindromicWords);

                // 79 :79. Extract All Words Starting with a Specific Letter

                // List<String> startingWithSpecificA= Arrays.stream(input.split(" "))
                // .filter(s->s.startsWith("h")).distinct()
                // .toList();

                // System.out.println(" StartingWithSpecificA Word : "+startingWithSpecificA);

                // 80 : 1. Find the second-highest salary
                // Given a list of employees, find the second-highest distinct salary.
                List<Employee> employees = List.of(
                                new Employee("Alice", "HR", 50000),
                                new Employee("Bob", "IT", 60000),
                                new Employee("Charlie", "HR", 55000),
                                new Employee("David", "IT", 60000));

                Optional<Double> secondHighestSalary = employees.stream()
                                .map(Employee::salary)
                                .distinct()
                                .sorted(Comparator.reverseOrder())
                                .skip(1)
                                .findFirst();

                System.out.println("Second Highest Salary: " + secondHighestSalary.orElse(null));

                // 2. Count the frequency of each character
                // Given a string, count how many times each character appears using Streams.
                // String input = "hello world";
                // Map<Character, Long> charFrequency = input.chars()
                // .mapToObj(c -> (char) c)
                // .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
                // System.out.println("Character Frequency: " + charFrequency);
                // 3. Find duplicate elements in a list
                // Find all duplicate elements using Java Streams.
                // List<Integer> numbers = List.of(1, 2, 3, 2, 4, 5, 1);
                // List<Integer> duplicates = numbers.stream()
                // .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                // .entrySet().stream()
                // .filter(entry -> entry.getValue() > 1)
                // .map(Map.Entry::getKey)
                // .toList();
                // System.out.println("Duplicate Elements: " + duplicates);
                // 4. Group employees by department
                // Given an employee list, group employees based on their department.
                // Map<String, List<Employee>> employeesByDepartment = employees.stream()
                // .collect(Collectors.groupingBy(Employee::department));
                // System.out.println("Employees by Department: " + employeesByDepartment);
                // 5. Find the highest-paid employee in each department
                // Using Streams and Collectors, find the employee with the maximum salary in
                // each department.
                // Map<String, Optional<Employee>> highestPaidByDepartment = employees.stream()
                // .collect(Collectors.groupingBy(Employee::department,
                // Collectors.maxBy(Comparator.comparingDouble(Employee::salary))));
                // System.out.println("Highest Paid Employee by Department: " +
                // highestPaidByDepartment);

                // Top 3 Salarys In Each Depeartment
                // Map<String, List<Employee>> top3Employees = employees.stream()
                // .collect(Collectors.groupingBy(Employee::department,
                // Collectors.collectingAndThen(
                // Collectors.toList(),
                // list -> list.stream().sorted(
                // Comparator.comparingDouble(Employee::salary).reversed())
                // .limit(3).toList())));
                // top3Employees.forEach((dept, top3List) -> {
                // System.out.println(dept + "->" + top3List);

                // });
                // System.out.println("Top 3 Employees", top3Employees);

                // Day 48
                // q1 :Second-Largest Distinct Value (Classic)
                // List<Integer> nums = List.of(4, 9, 9, 2, 7, 4, 1);

                // Optional<Integer> resOptional =
                // nums.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst();
                // System.out.println("Response :" + resOptional.get());

                // q2 : Group and Count Frequencies
                // List<String> words = List.of("java", "stream", "java", "api", "stream",
                // "java");
                // Map<String,Long>
                // groupAndCount=words.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
                // System.out.println("Result : "+ groupAndCount);

                // 3. Flatten, Deduplicate, and Normalize
                // List<List<String>> teams = List.of(
                //                 List.of(" Alice ", "bob"),
                //                 List.of("BOB", "charlie"),
                //                 List.of("alice", " dana "));

                // List<String> flattenList=teams.stream().flatMap(List::stream).map(String::trim).map(String::toLowerCase).distinct().collect(Collectors.toList());
                // System.out.println("Flattern Result : "+flattenList);

                // 4 .4. Partition + Aggregate in One Pass
                // Task: i . Compute the average salary per department, 
                // or partition employees into salary >= 100 vs. < 100.
                List<Employee> employeesList = List.of(
                new Employee("Asha", "Eng", 120),
                new Employee("Rohan", "Eng", 95),
                new Employee("Meera", "HR", 70),
                new Employee("Kabir", "Sales", 85)
                );

                employeesList.stream().collect(Collectors.groupingBy(Employee::department, Collectors.averagingDouble(Employee::salary)))
                .forEach((department, avgSalary) -> System.out.println("Department: " +department + ", Average Salary: " + avgSalary));

                //5. Partitioning employees into salary >= 100 vs. < 100
                Map<Boolean, List<Employee>> partitionedEmployees = employeesList.stream()
                .collect(Collectors.partitioningBy(emp -> emp.salary >= 100));
                System.out.println("Employees with salary >= 100: " + partitionedEmployees.get(true));
                System.out.println("Employees with salary < 100: " + partitionedEmployees.get(false)); 
                
                // 5. First Non-Repeating Character (via List)
                List<Character> chars = List.of('s', 'w', 'i', 'f', 't', 's', 'w');
                Optional<Character> firstNonRepeatingChar = chars.stream()
                .filter(c -> chars.indexOf(c) == chars.lastIndexOf(c))
                .findFirst();
                System.out.println("First Non-Repeating Character: " + firstNonRepeatingChar.orElse(null));





        }

        /**
         * Employee
         */
        public record Employee(String name, String department, double salary) {

        }
}
